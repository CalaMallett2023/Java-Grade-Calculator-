import java.util.ArrayList;

/**
 * Shows a course containing a collection of assessments.
 * Provides clear information and methods shared by all course types.
 */
public abstract class Course 
{
    private String name;
    private ArrayList<Assessment> assessments;

    /**
     * Constructs a course with an emppty assessment list.
     * @param courseName the name of the course
     */
    public Course(String courseName)
    {
        name = courseName;
        assessments = new ArrayList<Assessment>();
    }
    /**
     * Gets the name of the course.
     * @return the course name.
     */
    public String getName()
    {
        return name;
    }
    /**
     * Gets the assessments belonging to the course.
     * @return the list of assessments
     */
    public ArrayList<Assessment> getAssessments()
    {
        return assessments;
    }
    /**
     * Adds an assessment to the course.
     * @param assessment the assessment being added
     */
    public void addAssessment(Assessment assessment)
    {
        assessments.add(assessment);
    }
    /**
     * Counts assessments that have not been graded
     * @return the number of ungraded assessmentts
     */
    public int countUngraded()
    {
        int count = 0;

        for (Assessment assessment : assessments)
        {
            if (!assessment.isGraded())
            {
                count++;
            }
        }
        return count;
    }
    /**
     * Calculates the current numerical grade.
     * @return the current grade or -1 if no grade exists.
     */
    public abstract double calculateGrade();

    /**
     * Gets the grading method used by the course.
     * @return the current grade or -1 if no grade exists
     */
    public abstract String getGradingMethod();

    /**
     * Calculates a hypothetical grade.
     * @param index the selected assessment index
     * @param score the hypothetical score
     * @return the projected grade
     */
    public abstract double calculateHypotheticalGrade(
            int index, double score);
    /**
     * Calculate the score needed to reach a target grade.
     * @param targetGrade the desired course grade
     * @Return the needed score
     */
    public abstract double calculateNeededScore(
              double targetGrade);
    /**
     * Converts a numerical grade into a letter grade.
     * @param grade the numerical grade
     * @return the letter grade
     */
    public static String getLetterGrade(double grade)
    {
        if (grade < 0)
        {
            return "N/A";
        }
        else if (grade >= 90)
        {
            return "A";
        }
        else if (grade >= 80)
        {
            return "B";
        }
        else if (grade >= 70)
        {
            return "C";
        }
        else if (grade >= 60)
        {
            return "D";
        }
        else
        {
            return "F";
        }
        
    }
}
