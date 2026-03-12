package com.example.demo.config;

import com.example.demo.entity.*;
import com.example.demo.repository.*;
import com.github.javafaker.Faker;
import lombok.RequiredArgsConstructor;
import org.jspecify.annotations.NonNull;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

import java.time.LocalDateTime;
import java.util.Random;

@Configuration
@RequiredArgsConstructor
public class FakeDataLoader implements CommandLineRunner {

    private final BCryptPasswordEncoder bCryptPasswordEncoder = new BCryptPasswordEncoder();

    private final UserRepository userRepo;
    private final UserStatRepository userStatsRepo;
    private final UserGoalRepository userGoalsRepo;

    private final SubjectRepository subjectRepo;
    private final ChapterRepository chapterRepo;
    private final LessonRepository lessonRepo;

    private final FlashcardRepository flashcardRepo;
    private final QuestionRepository questionRepo;
    private final AnswerRepository answerRepo;

    private final MatchGameRepository matchGameRepo;
    private final MatchCardRepository matchCardRepo;

    Faker faker = new Faker();
    Random random = new Random();

    @Override
    public void run(String @NonNull ... args) {

        if(userRepo.count() > 0){
            return;
        }

        // =====================
        // USERS
        // =====================

        for(int u=1; u<=10; u++){

            User user = new User();

            user.setFullName(faker.name().fullName());
            user.setEmail(faker.internet().emailAddress());
            user.setPassword(bCryptPasswordEncoder.encode("123456"));
            user.setAvatarUrl(faker.internet().avatar());
            user.setIsPremium(random.nextBoolean());

            userRepo.save(user);

            // USER STATS
            UserStat stats = new UserStat();
            stats.setUser(user);
            stats.setTotalXP(random.nextInt(5000));
            stats.setTotalLesson(random.nextInt(200));
            stats.setAccuracyPercent(random.nextFloat()*100);
            stats.setStreakDays(random.nextInt(30));
            stats.setLastStudyDate(LocalDateTime.now());

            userStatsRepo.save(stats);

            // USER GOALS
            UserGoal goals = new UserGoal();
            goals.setUser(user);
            goals.setDailyLesson(3);
            goals.setDailyXP(100);
            goals.setDailyMinutes(20);

            userGoalsRepo.save(goals);
        }

        // =====================
        // SUBJECTS
        // =====================

        for(int s=1; s<=3; s++){

            Subject subject = new Subject();
            subject.setSubjectName("Math Subject " + s);
            subject.setIcon("math_icon");
            subject.setColor("#FF5733");

            subjectRepo.save(subject);

            // =====================
            // CHAPTER
            // =====================

            for(int c=1; c<=3; c++){

                Chapter chapter = new Chapter();
                chapter.setSubject(subject);
                chapter.setChapterName("Chapter " + c);
                chapter.setChapterOrder(c);

                chapterRepo.save(chapter);

                // =====================
                // LESSON
                // =====================

                for(int l=1; l<=5; l++){

                    Lesson lesson = new Lesson();
                    lesson.setChapter(chapter);
                    lesson.setLessonName("Lesson " + l);
                    lesson.setLessonType("quiz");
                    lesson.setLessonOrder(l);
                    lesson.setXpReward(10);

                    lessonRepo.save(lesson);

                    // =====================
                    // FLASHCARDS
                    // =====================

                    for(int f=1; f<=5; f++){

                        Flashcard card = new Flashcard();
                        card.setLesson(lesson);
                        card.setFrontText("Formula " + faker.number().numberBetween(1,100));
                        card.setBackText(faker.lorem().sentence());
                        card.setHint("Hint " + f);

                        flashcardRepo.save(card);
                    }

                    // =====================
                    // QUESTIONS
                    // =====================

                    for(int q=1; q<=5; q++){

                        Question question = new Question();
                        question.setLesson(lesson);
                        question.setContent("Solve: " + random.nextInt(50) + " + " + random.nextInt(50));
                        question.setDifficult("easy");
                        question.setQuestionType("mcq");

                        questionRepo.save(question);

                        // ANSWERS
                        for(int a=1; a<=4; a++){

                            Answer answer = new Answer();
                            answer.setQuestion(question);
                            answer.setContent("Answer " + a);
                            answer.setCorrect(a == 1);

                            answerRepo.save(answer);
                        }
                    }

                    // =====================
                    // MATCH GAME
                    // =====================

                    MatchGame game = new MatchGame();
                    game.setLesson(lesson);
                    game.setGameName("Match Game " + lesson.getLessonName());
                    game.setTimeLimit(60);

                    matchGameRepo.save(game);

                    // MATCH CARDS
                    for(int i=1;i<=8;i++){

                        MatchCard term = new MatchCard();
                        term.setGame(game);
                        term.setCardText("Term " + i);
                        term.setCardType("term");
                        term.setPairKey(String.valueOf(i));

                        MatchCard definition = new MatchCard();
                        definition.setGame(game);
                        definition.setCardText("Definition " + i);
                        definition.setCardType("definition");
                        definition.setPairKey(String.valueOf(i));

                        matchCardRepo.save(term);
                        matchCardRepo.save(definition);
                    }

                }
            }
        }

        System.out.println("FAKE DATA CREATED SUCCESSFULLY");
    }
}