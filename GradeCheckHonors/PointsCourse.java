/**
 * Shows a course that uses point based grading.
 * Calculates current grades, hypothetical grades, and points needed to reach the desired grades.
 */
public class PointsCourse extends Course 
{
    /**
     * Constructs a points based course
     * @param courseName the name of the course.
     */
    public PointsCourse(String courseName)
    {
        super(courseName);
    }
    /**
     * Gets the grading method.
     * @return the name of the grading method .
     */
    @Override 
    public String getGradingMethod()
    {
        return "Points";
    }
    /**
     * Calculates the total possible points.
     * @return the total possible points
     */
    public double getTotalPoints()
    {
        double totalPoints = 0;

        for (Assessment assessment : getAssessments())
        {
            totalPoints = totalPoints
                + assessment.getValue();
        }
        return totalPoints;
    }
    /**
     * Calculates the current points based grade.
     * Ungraded assessments are not included.
     * @return the current grade or -1 if unavailable 
     */
    @Override 
    public double calculateGrade()
    {
        double earnedPoints = 0;
        double possiblePoints = 0;

        for (Assessment assessment : getAssessments())
        {
            if (assessment.isGraded())
            {
                earnedPoints = earnedPoints
                   + assessment.getScore();
                
                possiblePoints = possiblePoints
                    + assessment.getValue();
            }
        }
        if (possiblePoints == 0)
        {
            return -1;
        }
        return (earnedPoints / possiblePoints) * 100;
    }
    /**
     * Calculates a hypothetical points based grade.
     * without changing the actual assessment score
     * @param index the selected assessment index
     * @param score the hypothetical points earned 
     * @return the projected grade or -1 if invalid
     */
    @Override 
    public double calculateHypotheticalGrade(int index, double score)
    {
        if (index < 0 || index >= getAssessments().size())
        {
            return -1;
        }
        if (!(score >= 0
            && score <= getAssessments().get(index).getValue()))
        {
            return -1;
        }
        double earnedPoints = 0;
        double possiblePoints = 0;

        for (int i = 0; i < getAssessments().size(); i++)
        {
            Assessment assessment = getAssessments().get(i);

            if (i == index)
            {
                earnedPoints = earnedPoints + score;

                possiblePoints = possiblePoints
                    + assessment.getValue();
            }
            else if (assessment.isGraded())
            {
                earnedPoints = earnedPoints
                   + assessment.getScore();

                possiblePoints = possiblePoints
                    + assessment.getValue();
            }
        }
        if (possiblePoints == 0)
        {
            return -1;
        }
        return (earnedPoints / possiblePoints) * 100;
    }
    /**
     * Calculates the points needed to reach a desired grade when exactly one assessment is ungraded.
     * @param targetGrade the desired final course grade.
     * @return the required points or -1 if unavailable 
     */
    @Override 
    public double calculateNeededScore(double targetGrade)
    {
        if (countUngraded() != 1
             || !(targetGrade >= 0 && targetGrade <= 100))
        {
            return -1;
        }
        double earnedPoints = 0;
        double remainingPoints = 0;

        for (Assessment assessment : getAssessments())
        {
            if (assessment.isGraded())
            {
                earnedPoints = earnedPoints
                   + assessment.getScore();
            }
            else
            {
                remainingPoints = assessment.getValue();
            }
        }
        if (remainingPoints <= 0)
        {
            return -1;
        }
        double neededScore = (targetGrade / 100)
            * getTotalPoints() - earnedPoints;

        if (neededScore < 0)
        {
            return 0;
        }
        return neededScore;
    }
}