import java.util.Scanner;
import java.util.ArrayList;

/**
 * Provides an interactive grade planner that allows students to manage courses, explore grades, and plan academic goals.
 */
public class Main
{
    private static final double MIN_GRADE = 0.0;
    private static final double MAX_GRADE = 100.0;
    private static final double UNGRADED = -1.0;

    /**
     * Startts the interactive grade planner
     * @param args command line arguments.
     */
    public static void main(String[] args)
    {
        Scanner input = new Scanner(System.in);
        ArrayList<Course> courses = new ArrayList<Course>();

        int choice = 0;

        displayWelcome();

        while (choice != 4)
        {
            displayMainMenu();

            while (!input.hasNextInt())
            {
                System.out.println("Oops! That's not a menu option.");
                System.out.print("Try a number from 1 to 4: ");
                input.next();
            }
            choice = input.nextInt();
            input.nextLine();

            System.out.println();

            if (choice == 1)
            {
                addCourse(input, courses);
            }
            else if (choice == 2)
            {
                displayCourses(courses);
            }
            else if (choice == 3)
            {
                System.out.println("Time to make your next academic move!");
                manageCourse(input, courses);
            }
            else if (choice == 4)
            {
                System.out.println("That's a wrap, friend!");
                System.out.println("Keep showing up for your goals.");
                System.out.println("Your academic comeback starts with you!");
            }
            else
            {
                System.out.println("Oh no! That option didn't make the cut.");
                System.out.println("Let's stick to number 1 through 4.");
            }
            System.out.println();
        }
        input.close();
    }
    /** 
     * Display the welcome message for the grade planner.
     */
    public static void displayWelcome()
    {
        System.out.println(
                 "+==========================================================+");
        System.out.println(
                  "              GRADE CHECK: THE HONORS EDITION");
        System.out.println(
                 "+===========================================================+");
        System.out.println();
        System.out.println("Hey, Friend! Welcome back!");
        System.out.println("Grades stressing you out? Say less!");
        System.out.println("Your grades, Your goals, Your comeback.");
        System.out.println();
        System.out.println("Let's see where you stand out and");
        System.out.println("figure out your next academic move!");
        System.out.println();
    }
    /**
     * Display the main navigaion options.
     */
    public static void displayMainMenu()
    {
        System.out.println(
                "+-------------------------------------------------------------+");
        System.out.println(
                "                  YOUR GRADE HUB");
        System.out.println(
                "+-------------------------------------------------------------+");
        System.out.println("1. Add a new course");
        System.out.println("2. View my course collection");
        System.out.println("3. Manage a course");
        System.out.println("4. Exit grade planner");
        System.out.println(
                "+--------------------------------------------------------------+");
        System.out.println();
        System.out.println("What's the move, Friend?");
    }
    /**
     * Adds a new course to the student's course collection.
     * @param input the Scanner used for user input
     * @param courses the collection of courses.
     */
    public static void addCourse(Scanner input,
            ArrayList<Course> courses)
    {
        System.out.println(
                 "+--------------------------------------------------------------+");
        System.out.println(
                 "              COURSE SETUP");
        System.out.println(
                 "+---------------------------------------------------------------+");
        System.out.println();
        System.out.println("Yesss! A new course, a new opportunity.");
        System.out.print("Okayyy! First things first! Course name: ");
        String courseName = input.nextLine();

        while (courseName.trim().isEmpty())
        {
            System.out.println("Oh no friend! Your course needs a name.");
            System.out.print("no worries, Let's try that again: ");
            courseName = input.nextLine();
        }
        System.out.println();
 
        System.out.println("Okay, give me the tea! How does your professor calculate grades?");
        System.out.println("1. Weighted grading");
        System.out.println("2. Points based grading");
        System.out.print("What's your grading style? ");

        int gradingChoice = 0;

        while (gradingChoice != 1 && gradingChoice != 2)
        {
            if (input.hasNextInt())
            {
                gradingChoice = input.nextInt();
                input.nextLine();
            }
            else
            {
                input.nextLine();
                gradingChoice = 0;
            }
            if (gradingChoice != 1 && gradingChoice != 2)
            {
                System.out.println();
                System.out.println("Uh Oh! That didn't make the cut.");
                System.out.print("Let's stick to 1 or 2: ");
            }
        }
        Course course;

        if (gradingChoice == 1)
        {
            course = new WeightedCourse(courseName);
        }
        else
        {
            course = new PointsCourse(courseName);
        }
        courses.add(course);

        System.out.println();
        System.out.println("Look at you getting organized!");
        System.out.println(courseName 
                   + " has been added to your course collection.");
        System.out.println("Yayy! One step closer to your academic goals!");
    }
    /**
     * Displays the students course collection
     * grading methods, and current grades.
     * @param courses the collection of courses.
     */
    public static void displayCourses(ArrayList<Course> courses)
    {
        System.out.println();
        System.out.println(
                "+===============================================================+");
        System.out.println(
                "                 YOUR COURSE COLLECTION");
        System.out.println(
                "+===============================================================+");
        System.out.println();

        if (courses.isEmpty())
        {
            System.out.println("That's weird Friend, your collection is empty!");
            System.out.println("I got you! Add a course to get your journey started.");
            return;
        }
        System.out.println("Yess! Look at you building your academic future!");
        System.out.println();

        for (int i = 0; i < courses.size(); i++)
        {
            Course course = courses.get(i);

            System.out.println((i + 1) + ". "
                   + course.getName());
            System.out.println("Grading style: "
                   + course.getGradingMethod());
            double grade = course.calculateGrade();

            if (grade < 0)
            {
                System.out.println("Current grade: Not graded yet");
            }
            else
            {
                System.out.printf("Current grade: %.2f%%%n", 
                      grade);
            }
            System.out.println();
            
        }
        System.out.println("Total courses: " + courses.size());
        System.out.println("Every course is another step toward your goals!");
    }
    /**
     * Allows the student to select and manage a course.
     * @param input the scanner for student input.
     * @param courses the collection of courses.
     */
    public static void manageCourse(Scanner input,
            ArrayList<Course> courses)
    {
        if (courses.isEmpty())
        {
            System.out.println("Wait Friend, your collection is empty!");
            System.out.println("Add a course before managing one.");
            return;
        }
        displayCourses(courses);

        System.out.println("Okay tell me, Which course are we working on today?");
        System.out.println("Enter 0 to return to your Grade Hub.");

        int courseChoice = -1;

        while (courseChoice < 0 || courseChoice > courses.size())
        {
            System.out.print("Choose your course: ");

            if (input.hasNextInt())
            {
                courseChoice = input.nextInt();
                input.nextLine();

                if (courseChoice < 0
                     || courseChoice > courses.size())
                {
                    System.out.println("Ooops! Choose a valid course.");
                }
            }
            else
            {
                input.nextLine();
                System.out.println("Okay Friend, please enter a number.");
            }
        }
        if (courseChoice == 0)
        {
            return;
        }
        Course course = courses.get(courseChoice - 1);

        courseDashboard(input, course);
    }
    /**
     * Display the management menu for a selected course.
     * @param input the scanner for student input
     * @param course the selected course 
     */
    public static void courseDashboard(Scanner input,
           Course course)
    {
        int choice = 0;

        while (choice != 7)
        {
            System.out.println();
            System.out.println(
                     "+=============================================================+");
            System.out.println("                           YOUR COURSE DASHBOARD");
            System.out.println(
                     "+===============================================================+");
            System.out.println("Course: " + course.getName());
            System.out.println("Grading style: "
                  + course.getGradingMethod());
            
            System.out.println();
            System.out.println("1. Add an assessment");
            System.out.println("2. View my assessments");
            System.out.println("3. Check my current grade");
            System.out.println("4. What-If Lab");
            System.out.println("5. Goal Getter");
            System.out.println("6. Update an assessment score");
            System.out.println("7. Return to Grade Hub");

            System.out.println(
                     "+==============================================================+");

            System.out.print("What's our next move, Friend? ");

            if (input.hasNextInt())
            {
                choice = input.nextInt();
                input.nextLine();
            }
            else
            {
                input.nextLine();
                choice = 0;
            }
            if (choice == 1)
            {
                addAssessment(input, course);
            }
            else if (choice == 2)
            {
                displayAssessments(course);
            }
            else if (choice == 3)
            {
                displayCurrentGrade(course);
            }
            else if (choice == 4)
            {
                whatIfLab(input, course);
            }
            else if (choice == 5)
            {
                goalGetter(input, course);
            }
            else if (choice == 7)
            {
                System.out.println("Back to your Grade Hub!");
            }
            else if (choice == 6)
            {
                updateAssessmentScore(input, course);
            }
            else
            {
                System.out.println("Whoopsie! Choose a number from 1 to 7.");
            }
                     
        }
    }
    /**
     * Adds a new assessment to the selected course.
     * Valiadates assessment values and earned score.
     * @param input the scanner for student input.
     * @param course the selected course
     */
    public static void addAssessment(Scanner input,
             Course course)
    {
        System.out.println();
        System.out.println(
              "+==============================================================+");
        System.out.println("                 LET'S TALK ASSESSMENTS");
        System.out.println(
               "+============================================================+");

        System.out.println("Course: " + course.getName());
        System.out.println("Let's see what your professor has planned!");
        System.out.println();

        double maxValue = Double.MAX_VALUE;
        boolean weighted = course instanceof WeightedCourse;

        if (weighted)
        {
            double totalWeight = 0;

            for (Assessment assessment : course.getAssessments())
            {
                totalWeight = totalWeight + assessment.getValue();
            }
            maxValue = MAX_GRADE - totalWeight;

            System.out.println("Remaining weight: "
                    + maxValue + "%");
            
            if (maxValue <= 0)
            {
                System.out.println("Okayy! your weights are already at 100%!");
                return;
            }
        }
        System.out.print("What's the assessment name? ");
        String name = input.nextLine();

        while (name.trim().isEmpty())
        {
            System.out.print("Nice, give your assessment a name: ");
            name = input.nextLine();
        }
        double value = 0;

        while (value <= 0 || value > maxValue)
        {
            if (weighted)
            {
                System.out.print("Enter the assessment weight (%): ");
            }
            else
            {
                System.out.print("Enter the total possible points: ");
            }
            if (input.hasNextDouble())
            {
                value = input.nextDouble();
                input.nextLine();

                if (!Double.isFinite(value)
                      || value <= 0 || value > maxValue)
                {
                    System.out.println("Oops! Enter a valid amount.");
                    value = 0;
                }
            }
            else
            {
                input.nextLine();
                System.out.println("Friend, please enter a number.");
            }
        }
        double maxScore;

        if (weighted)
        {
            maxScore = MAX_GRADE;
        }
        else
        {
            maxScore = value;
        }
        double score = UNGRADED;
        boolean validScore = false;

        System.out.println();
        System.out.println("Already graded? Perfect! Let's enter that score");
        System.out.println("Not graded yet? Enter -1.");

        while (!validScore)
        {
            System.out.print("Enter your earned score: ");

            if (input.hasNextDouble())
            {
                score = input.nextDouble();
                input.nextLine();

                if (score == UNGRADED
                      || (score >= MIN_GRADE && score <= maxScore))
                {
                    validScore = true;
                }
                else
                {
                    System.out.println("Oh no! That score is not valid.");
                    System.out.println("Enter a score between 0 and "
                          + maxScore + ", or -1.");
                }
            }
            else
            {
                input.nextLine();
                System.out.println("Friend, please enter a number.");
            }
        }
        Assessment assessment = new Assessment(name, score, value);

        course.addAssessment(assessment);
        System.out.println();
        System.out.println("Look at you staying on top of things!");
        System.out.println(name + " has been successfully added.");

        if (score == UNGRADED)
        {
            System.out.println("No grade yet? No stress, Friend!");
            System.out.println("You can update your score later.");
        }
        System.out.println("Every assessment is a chance to level up!");
            
    }
    /**
     * Display the assessments for the selcted course
     * Shows assessmtn values, scores, and grading status
     * @param course the selected course
     */
    public static void displayAssessments(Course course)
    {
        System.out.println();
        System.out.println(
                "+==========================================================+");
        System.out.println(
                "                   YOUR ASSESSMENT COLLECTION");
        System.out.println(
                "+==========================================================+");

        System.out.println("Course: " + course.getName());
        System.out.println("Grading style: "
                 + course.getGradingMethod());
        System.out.println();

        if (course.getAssessments().isEmpty())
        {
            System.out.println("Nothing to see yet, Friend!");
            System.out.println("Add an assessment to get started.");
            return;
        }
        System.out.println("Okayyy! Let's see what we're working with.");
        System.out.println();

        boolean weighted = course instanceof WeightedCourse;

        for (int i = 0; i < course.getAssessments().size(); i++)
        {
            Assessment assessment = course.getAssessments().get(i);

            System.out.println((i + 1) + ". "
                + assessment.getName());
            
            if (weighted)
            {
                System.out.printf("Weight: %.2f%%%n", 
                     assessment.getValue());
            }
            else
            {
                System.out.printf("Possible points: %.2f%n", 
                       assessment.getValue());
            }
            if (assessment.getScore() == UNGRADED)
            {
                System.out.println("Earned score: Not graded yet");
            }
            else if (weighted)
            {
                System.out.printf("Earned score: %.2f%%%n", 
                       assessment.getScore());   
            }
            else 
            {
                System.out.printf("Earned score: %.2f / %.2f%n",
                     assessment.getScore(),
                     assessment.getValue());
            }
            System.out.println();
        }
        System.out.println("Total assessments: "
             + course.getAssessments().size());

        System.out.println("Stay ready so you don't have to get ready!");

    }
    /**
     * Display the current grade for the course 
     * Excludes assessments that have not been graded
     * @param course the selected course
     */
    public static void displayCurrentGrade(Course course)
    {
        System.out.println();
        System.out.println(
                "+=======================================================+");
        System.out.println(
                "            YOUR GRADE REALITY CHECK");
        System.out.println(
              "+=========================================================+");
        
        System.out.println("Course: " + course.getName());
        System.out.println("Grading style: "
            + course.getGradingMethod());

        System.out.println();
        System.out.println("Okay Friend, let's see where you stand!");
        System.out.println();

        double totalEarned = 0;
        double totalPossible = 0;
        int gradedCount = 0;

        boolean weighted = course instanceof WeightedCourse;

        for (Assessment assessment : course.getAssessments())
        {
            if (assessment.getScore() != UNGRADED)
            {
                if (weighted)
                {
                    totalEarned = totalEarned
                       + assessment.getScore()
                       * assessment.getValue() / MAX_GRADE;
                }
                else 
                {
                    totalEarned = totalEarned
                      + assessment.getScore();
                }
                totalPossible = totalPossible
                   + assessment.getValue();

                gradedCount++;
            }
        }
        if (gradedCount == 0 || totalPossible == 0)
        {
            System.out.println("No grades yet? No worries, Friend!");
            System.out.println("Your academic story is just beginning.");
            return;
        }
        double currentGrade = totalEarned
           / totalPossible * MAX_GRADE;
        System.out.printf("Current grade: %.2f%%%n", currentGrade);
        System.out.println("Graded assessments: " + gradedCount);
        System.out.println("Ungraded assessments: "
              + (course.getAssessments().size() - gradedCount));
        System.out.println();

        if (currentGrade >= 90)
        {
            System.out.println("Yesss! Honors energy activated!");
            System.out.println("Keep showing up for yourself!");
        }
        else if (currentGrade >= 80)
        {
            System.out.println("Okayyy! You're making moves!");
            System.out.println("That next level is within reach.");
        }
        else if (currentGrade >= 70)
        {
            System.out.println("You're still in the game, Friend!");
            System.out.println("Let's turn progress into success.");  
        }
        else if (currentGrade >= 60)
        {
            System.out.println("We have some work to do, Friend!");
            System.out.println("Your comeback starts now.");
        }
        else
        {
            System.out.println("This grade is not your final story!");
            System.out.println("Let's build your academic comeback.");
        }
        System.out.println();
        System.out.println("Your grades, Your goals, Your comeback.");


    }
    /**
     * Calculates a hypothetical grade without changing the student actual assessment scores
     * @param input the scanner for student input
     * @param course the selected course
     */
    public static void whatIfLab(Scanner input, Course course)
    {
        System.out.println();
        System.out.println(
              "+==========================================================+");
        System.out.println(
               "              YOUR WHAT-IF LAB");
        System.out.println(
              "+===========================================================+");
        System.out.println("Course: " + course.getName());
        System.out.println("What if your next grade changes everything?");
        System.out.println("Let's experiment with your academic future!");
        System.out.println();

        if (course.getAssessments().isEmpty())
        {
            System.out.println("Friend, add an assessment first!");
            return;
        }
        displayAssessments(course);

        int assessmentChoice = -1;

        while (assessmentChoice < 0
            || assessmentChoice > course.getAssessments().size())
        {
            System.out.println("Enter 0 to return to your dashboard.");
            System.out.println("Choose an assessment to experiment with: ");

            if (input.hasNextInt())
            {
                assessmentChoice = input.nextInt();
                input.nextLine();

                if(assessmentChoice < 0
                    || assessmentChoice > course.getAssessments().size())
                {
                    System.out.println("Whoopsie! Choose a valid assessment.");
                }
            }
            else
            {
                input.nextLine();
                System.out.println("Friend, please enter a number.");
            }
        }
        if (assessmentChoice == 0)
        {
            return;
        }
        Assessment selected = course.getAssessments()
           .get(assessmentChoice - 1);
        
        boolean weighted = course instanceof WeightedCourse;

        double maxScore;

        if (weighted)
        {
            maxScore = MAX_GRADE;
        }
        else
        {
            maxScore = selected.getValue();
        }
        double hypotheticalScore = -1;

        while (hypotheticalScore < MIN_GRADE
            || hypotheticalScore > maxScore)
        {
            System.out.println();
            System.out.println("Assessment: " + selected.getName());
            System.out.println("What score are we manifesting? ");

            if (input.hasNextDouble())
            {
                hypotheticalScore = input.nextDouble();
                input.nextLine();

                if (!Double.isFinite(hypotheticalScore)
                    || hypotheticalScore < MIN_GRADE
                    || hypotheticalScore > maxScore)
                {
                    System.out.println("Enter a score between 0 and "
                       + maxScore + ".");
                    hypotheticalScore = -1;

                }
            }
            else
            {
                input.nextLine();
                System.out.println("Friend, please eneter a number.");
                
            }
        }
        double totalEarned = 0;
        double totalPossible = 0;

        for (Assessment assessment : course.getAssessments())
        {
            double score = assessment.getScore();

            if (assessment == selected)
            {
                score = hypotheticalScore;
            }
            if (score != UNGRADED)
            {
                if (weighted)
                {
                    totalEarned = totalEarned
                     + score * assessment.getValue() / MAX_GRADE;
                }
                else 
                {
                    totalEarned = totalEarned + score;
                }
                totalPossible = totalPossible
                  + assessment.getValue();
            }
        }
        if (totalPossible == 0)
        {
           System.out.println("There is not enough information yet.");
           return;
        }
        double projectedGrade = totalEarned
           / totalPossible * MAX_GRADE;
        System.out.println();
        System.out.println("THE POSSIBILITIES ARE LOOKING GOOD!");
        System.out.println("Assessment: " + selected.getName());

        System.out.printf("Hypothetical score: %.2f%n",
              hypotheticalScore);
        System.out.printf("Projected grade: %.2f%%%n",
            projectedGrade);
        System.out.println();

        if (projectedGrade >= 90)
        {
           System.out.println("Yess! That is honors potential!");
        }
        else if (projectedGrade >= 80)
        {
           System.out.println("Okayyy! Look at that progress!");
        }
        else 
        {
           System.out.println("Every possibility is a chance to improve.");
        }
        System.out.println("Remember, this is only a simulation.");
        System.out.println("Your actual grades have not changed");
        System.out.println("Dream it, plan it, then make it happen!");
    }
    /**
     * Calculates the average score needed on remaining assessments to achieve a desired final grade.
     * @param input the scanner for student input
     * @param course the selected course
     */
    public static void goalGetter(Scanner input, Course course)
    {
        System.out.println();
        System.out.println(
             "+=====================================================+");
        System.out.println(
              "            YOUR GOAL GETTER");
        System.out.println(
              "+=====================================================+");
        
        System.out.println("Course: " + course.getName());
        System.out.println("We are not just hoping for good grades.");
        System.out.println("We are making a plan to get them!");
        System.out.println();

        if (course.getAssessments().isEmpty())
        {
            System.out.println("Friend, add your assessments first!");
            return;
        }
        boolean weighted = course instanceof WeightedCourse;

        double totalPossible = 0;
        double totalEarned = 0;
        double remainingValue = 0;
        int remainingCount = 0;

        for (Assessment assessment : course.getAssessments())
        {
            totalPossible = totalPossible
              + assessment.getValue();
            
            if (assessment.getScore() == UNGRADED)
            {
                remainingValue = remainingValue
                   + assessment.getValue();
                
                remainingCount++;
            }
            else 
            {
                if (weighted)
                {
                    totalEarned = totalEarned
                       + assessment.getScore()
                       * assessment.getValue() / MAX_GRADE;
                }
                else 
                {
                    totalEarned = totalEarned
                      + assessment.getScore();
                }
            }
        }
        if (weighted
            && Math.abs(totalPossible - MAX_GRADE) > 0.000001)
        {
            System.out.println("Your course weights must total 100%.");
            System.out.println("Add your remaining assessments first.");
            return;
        }
        if (remainingCount == 0 || remainingValue == 0)
        {
            System.out.println("All listed assessments are graded!");
            System.out.println("Check your current grade instead.");
            return;
        }
        double targetGrade = -1;

        while (targetGrade < MIN_GRADE
            || targetGrade > MAX_GRADE)
        {
            System.out.print("What final grade are we aiming for? ");

            if (input.hasNextDouble())
            {
                targetGrade = input.nextDouble();
                input.nextLine();

                if (!Double.isFinite(targetGrade)
                    || targetGrade < MIN_GRADE
                    || targetGrade > MAX_GRADE)
                {
                    System.out.println("Enter a grade between 0 and 100.");
                    targetGrade = -1;
                }
            }
            else 
            {
                input.nextLine();
                System.out.println("Friend, please enter a number.");
            }
        }
        double targetEarned = targetGrade
           / MAX_GRADE * totalPossible;
        
        double neededEarned = targetEarned - totalEarned;

        double requiredAverage = neededEarned
          / remainingValue * MAX_GRADE;

        double highestPossible = (totalEarned + remainingValue)
           / totalPossible * MAX_GRADE;
        
        System.out.println();
        System.out.println("YOUR ACADEMIC GAME PLAN");

        System.out.printf("Target final grade: %.2f%%%n",
            targetGrade);
        System.out.println("Remaining assessments: "
             + remainingCount);
        System.out.printf("Highest possible final grade: %.2f%%%n",
             highestPossible);
        System.out.println();

        if (requiredAverage > MAX_GRADE + 0.000001)
        {
            System.out.println("Okayy Friend! let's adjust the game plan.");
            System.out.println("Your original goal is not reachable");
            System.out.println("with the remaining assessments.");

            System.out.printf("Required average: %.2f%%%n",
               requiredAverage);

            System.out.println("Let's aim for the best possible outcome!");
        }
        else if (requiredAverage <= MIN_GRADE)
        {
            System.out.println("Yess! Your target is already secured!");

            System.out.printf("Required average: %.2f%%%n",
               MIN_GRADE);
            System.out.println("Keep finishing strong, Friend!");
        }
        else 
        {
            requiredAverage = Math.min(requiredAverage, MAX_GRADE);

            System.out.printf("Required average: %.2f%%%n", 
               requiredAverage);

            System.out.println("Your goal is within reach!");
            System.out.println("Now you know what to work toward.");

            if (requiredAverage >= 90)
            {
                System.out.println("Time to activate that honors energy!");
            }
            else 
            {
                System.out.println("Stay consistent and trust your progress!");
            }
        }
        System.out.println();
        System.out.println("This plan uses all listed assessments.");
        System.out.println("Make sure your entire grading plan is enetered.");
        System.out.println("Your goals deserve a game plan!");
    }
    /**
     * Updates the score of an existing assessment.
     * @param input the scanner for student input
     * @param course the selected course
     */
    public static void updateAssessmentScore(Scanner input, Course course)
    {
        System.out.println();
        System.out.println(
              "+=======================================================+");
        System.out.println(
              "         YOUR GRADE GLOW UP");
        System.out.println(
              "+========================================================+");

        System.out.println("Course: " + course.getName());
        System.out.println("New grade just dropped?");
        System.out.println("Let's update your academic progress!");
        System.out.println();

        if (course.getAssessments().isEmpty())
        {
            System.out.println("Friend, add an assessment first!");
            return;
        }
        displayAssessments(course);

        int assessmentChoice = -1;

        while (assessmentChoice < 0
            || assessmentChoice > course.getAssessments().size())
        {
            System.out.println("Enter 0 to return to your dashboard.");
            System.out.println("Choose an assessment to update: ");

            if (input.hasNextInt())
            {
                assessmentChoice = input.nextInt();
                input.nextLine();

                if (assessmentChoice < 0
                     || assessmentChoice > course.getAssessments().size())
                {
                    System.out.println(
                         "Whoopsie! Choose a valid assessment.");
                }
            }
            else 
            {
                input.nextLine();
                System.out.println("Friend, please enter a number.");
            }
        }
        if (assessmentChoice == 0)
        {
            return;
        }
        Assessment selected = course.getAssessments()
            .get(assessmentChoice - 1);
        boolean weighted = course instanceof WeightedCourse;

        double maxScore;

        if (weighted)
        {
            maxScore = MAX_GRADE;
        }
        else 
        {
            maxScore = selected.getValue();
        }
        double oldScore = selected.getScore();

        System.out.println();
        System.out.println("Assessment: " + selected.getName());

        if (oldScore == UNGRADED)
        {
            System.out.println("Previous score: Not graded yet");
        }
        else 
        {
            System.out.printf("Previous score: %.2f%n", oldScore);
        }
        double newScore = -1;

        while (newScore < MIN_GRADE || newScore > maxScore)
        {
            System.out.print("What is your new score, Friend?");

            if (input.hasNextDouble())
            {
                newScore = input.nextDouble();
                input.nextLine();

                if (!Double.isFinite(newScore)
                    || newScore < MIN_GRADE
                    || newScore > maxScore)
                {
                    System.out.println("Enter a score between 0 and "
                       + maxScore + ".");
                    newScore = -1;
                }
            }
            else 
            {
                input.nextLine();
                System.out.println("Friend, please enter a number.");
            }
        }
        selected.setScore(newScore);

        System.out.println();
        System.out.println("GRADE UPDATE SUCCESSFUL!");
        System.out.println("Assessment: " + selected.getName());

        if (oldScore == UNGRADED)
        {
            System.out.println("Previous score: Ungraded");
        }
        else 
        {
            System.out.printf("Previous score: %.2f%n", oldScore);
        }
        System.out.printf("Updated score: %.2f%n", newScore);
        System.out.println();

        if(oldScore == UNGRADED)
        {
            System.out.println("Another grade officially in the books!");
        }
        else if (newScore > oldScore)
        {
            System.out.println("Yesss! We love to see improvements!");
            System.out.println("Your hard work is paying off!");
        }
        else if (newScore == oldScore)
        {
            System.out.println("Your score remains the same.");
        }
        else
        {
            System.out.println("One grade des not define your journey.");
            System.out.println("You got this Friend! keep moving forward.");
        }
        System.out.println();
        System.out.println("Your assessment has been updated.");
        System.out.println("Progress over perfection, always!");
    }

}