const {
  initializeTestEnvironment,
  assertFails,
  assertSucceeds,
} = require("@firebase/rules-unit-testing");
const { test, before, after, beforeEach } = require("node:test");
const fs = require("node:fs");

let testEnv;
const PROJECT_ID = process.env.GCP_PROJECT || "demo-no-project";
const ALICE_UID = "alice_123";
const BOB_UID = "bob_456";

const [emulatorHost, emulatorPortStr] = (
  process.env.FIRESTORE_EMULATOR_HOST || "127.0.0.1:8085"
).split(":");
const emulatorPort = parseInt(emulatorPortStr, 10);

before(async () => {
  const rules = fs.readFileSync("./firestore.rules", "utf8");
  testEnv = await initializeTestEnvironment({
    projectId: PROJECT_ID,
    firestore: {
      rules,
      host: emulatorHost,
      port: emulatorPort,
    },
  });
});

after(async () => {
  if (testEnv) {
    await testEnv.cleanup();
  }
});

beforeEach(async () => {
  if (testEnv) {
    await testEnv.clearFirestore();
  }
});

test("Unauthenticated user cannot read or write any user collection", async () => {
  const unauthDb = testEnv.unauthenticatedContext().firestore();
  const past = new Date(Date.now() - 2000);
  await assertFails(unauthDb.collection("users").doc(ALICE_UID).get());
  await assertFails(
    unauthDb
      .collection("users")
      .doc(ALICE_UID)
      .collection("favorite_lessons")
      .get()
  );
  await assertFails(
    unauthDb.collection("users").doc(ALICE_UID).set({
      userId: ALICE_UID,
      displayName: "Hacker",
      createdAt: past,
      updatedAt: past,
    })
  );
});

test("Owner can create, read, update profile while list and cross-user access fail", async () => {
  const aliceDb = testEnv.authenticatedContext(ALICE_UID).firestore();
  const bobDb = testEnv.authenticatedContext(BOB_UID).firestore();
  const created = new Date(Date.now() - 10000);
  const updated = new Date(Date.now() - 1000);

  await assertSucceeds(
    aliceDb.collection("users").doc(ALICE_UID).set({
      userId: ALICE_UID,
      displayName: "Alice Learner",
      email: "alice@example.com",
      createdAt: created,
      updatedAt: created,
    })
  );

  await assertSucceeds(aliceDb.collection("users").doc(ALICE_UID).get());
  await assertFails(aliceDb.collection("users").get());
  await assertFails(bobDb.collection("users").doc(ALICE_UID).get());

  await assertSucceeds(
    aliceDb.collection("users").doc(ALICE_UID).update({
      displayName: "Alice M. Learner",
      updatedAt: updated,
    })
  );

  // Reject immutable createdAt overwrite and shadow/ghost fields
  await assertFails(
    aliceDb.collection("users").doc(ALICE_UID).update({
      createdAt: updated,
      updatedAt: updated,
    })
  );
  await assertFails(
    aliceDb.collection("users").doc(ALICE_UID).update({
      isAdmin: true,
      updatedAt: updated,
    })
  );
});

test("Favorite lessons, completed lessons, and bookmarked questions follow owner isolation", async () => {
  const aliceDb = testEnv.authenticatedContext(ALICE_UID).firestore();
  const bobDb = testEnv.authenticatedContext(BOB_UID).firestore();
  const now = new Date(Date.now() - 2000);

  await assertSucceeds(
    aliceDb
      .collection("users")
      .doc(ALICE_UID)
      .collection("favorite_lessons")
      .doc("cs_1")
      .set({ userId: ALICE_UID, savedAt: now })
  );
  await assertSucceeds(
    aliceDb
      .collection("users")
      .doc(ALICE_UID)
      .collection("completed_lessons")
      .doc("cs_1")
      .set({ userId: ALICE_UID, subjectId: "crop_science", completedAt: now })
  );
  await assertSucceeds(
    aliceDb
      .collection("users")
      .doc(ALICE_UID)
      .collection("bookmarked_questions")
      .doc("q_cs_1")
      .set({ userId: ALICE_UID, subjectId: "crop_science", savedAt: now })
  );

  await assertSucceeds(
    aliceDb
      .collection("users")
      .doc(ALICE_UID)
      .collection("favorite_lessons")
      .get()
  );
  await assertFails(
    bobDb
      .collection("users")
      .doc(ALICE_UID)
      .collection("favorite_lessons")
      .get()
  );
  await assertFails(
    bobDb
      .collection("users")
      .doc(ALICE_UID)
      .collection("bookmarked_questions")
      .doc("q_cs_1")
      .delete()
  );

  // Reject extra @DocumentId 'id' field
  await assertFails(
    aliceDb
      .collection("users")
      .doc(ALICE_UID)
      .collection("favorite_lessons")
      .doc("cs_2")
      .set({ id: "cs_2", userId: ALICE_UID, savedAt: now })
  );
});

test("Quiz attempts and custom flashcards validate schema bounds and timestamps", async () => {
  const aliceDb = testEnv.authenticatedContext(ALICE_UID).firestore();
  const now = new Date(Date.now() - 5000);
  const future = new Date(Date.now() + 60000);

  await assertSucceeds(
    aliceDb
      .collection("users")
      .doc(ALICE_UID)
      .collection("quiz_attempts")
      .doc("att_1")
      .set({
        userId: ALICE_UID,
        subjectId: "mock_exam",
        score: 42,
        total: 50,
        durationSeconds: 1800,
        timedMode: true,
        createdAt: now,
      })
  );

  // Reject score > total and future timestamp
  await assertFails(
    aliceDb
      .collection("users")
      .doc(ALICE_UID)
      .collection("quiz_attempts")
      .doc("att_bad")
      .set({
        userId: ALICE_UID,
        subjectId: "mock_exam",
        score: 60,
        total: 50,
        durationSeconds: 1800,
        timedMode: true,
        createdAt: now,
      })
  );
  await assertFails(
    aliceDb
      .collection("users")
      .doc(ALICE_UID)
      .collection("quiz_attempts")
      .doc("att_future")
      .set({
        userId: ALICE_UID,
        subjectId: "mock_exam",
        score: 10,
        total: 50,
        durationSeconds: 100,
        timedMode: false,
        createdAt: future,
      })
  );

  await assertSucceeds(
    aliceDb
      .collection("users")
      .doc(ALICE_UID)
      .collection("custom_flashcards")
      .doc("card_1")
      .set({
        userId: ALICE_UID,
        subjectId: "animal_science",
        front: "Swine gestation trick?",
        back: "3 months, 3 weeks, 3 days (114 days)",
        category: "Animal Science",
        createdAt: now,
        updatedAt: now,
      })
  );

  await assertSucceeds(
    aliceDb
      .collection("users")
      .doc(ALICE_UID)
      .collection("custom_flashcards")
      .doc("card_1")
      .update({
        back: "3-3-3 = 114 days",
        updatedAt: new Date(Date.now() - 1000),
      })
  );
});

test("UserStudySettings enforces valid enums, numeric bounds, and owner isolation", async () => {
  const aliceDb = testEnv.authenticatedContext(ALICE_UID).firestore();
  const bobDb = testEnv.authenticatedContext(BOB_UID).firestore();
  const now = new Date(Date.now() - 5000);

  const validSettings = {
    userId: ALICE_UID,
    contrastMode: "LIGHT",
    textScaleFactor: 1.15,
    speechRate: 1.0,
    speechPitch: 1.0,
    audioFeedbackEnabled: true,
    autoProceedSeconds: 0,
    simpleModeEnabled: false,
    autoReadModule: false,
    languageCode: "en",
    examDateMillis: Date.now() + 86400000,
    customAppName: "Agri Lens Review",
    customAppSubtitle: "By MFRC",
    customAppTagline: "Move, Fight, Reach, Champion",
    customMockExamName: "AgLE Mock Board Exam",
    customCountdownName: "AgLE Examination Countdown",
    customModulesName: "6 Licensure Exam Areas",
    customFlashcardsName: "Flashcards",
    customFormulasName: "Formulas & Calculators",
    customMnemonicsName: "Mnemonics & Memory Aids",
    createdAt: now,
    updatedAt: now,
  };

  await assertSucceeds(
    aliceDb
      .collection("users")
      .doc(ALICE_UID)
      .collection("preferences")
      .doc("settings")
      .set(validSettings)
  );
  await assertFails(
    bobDb
      .collection("users")
      .doc(ALICE_UID)
      .collection("preferences")
      .doc("settings")
      .get()
  );
  await assertFails(
    aliceDb
      .collection("users")
      .doc(ALICE_UID)
      .collection("preferences")
      .doc("settings")
      .update({
        contrastMode: "NEON_INVALID",
        updatedAt: new Date(Date.now() - 1000),
      })
  );
});
