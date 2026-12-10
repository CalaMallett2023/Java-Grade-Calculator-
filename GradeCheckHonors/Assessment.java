/**
 * Shows an individul assessment in a course.
 * Stores the assessment name, score, and grading value.
 * A score of -1 shows an ungraded assessment.
 */
public class Assessment
{
    private String name;
    private double score;
    private double value;

    /**
     * Contructs an assessment with its grading information.
     * @param assessmentName the name of the assessment 
     * @param assessmenttScore the score earned 
     * @param assessmeentValue the weight or possible points
     */
    public Assessment(String assessmentName,
            double assessmentScore, double assessmentValue)
    {
        name = assessmentName;
        score = assessmentScore;
        value = assessmentValue;
    }

    /**
     * Gets the name of the assessment.
     * @return the assessment name
     */
    public String getName()
    {
        return name;
    }
    
    /**
     * Gets the score earned on the assessment.
     * @return the assessment score
     */
    public double getScore()
    {
        return score;
    }
    /**
     * Gets the weight or points
     * @return the grading value
     */
    public double getValue()
    {
        return value;
    }
    /**
     * Updates the assessment with a new score.
     * @param newScore the updated score
     */
    public void setScore(double newScore)
    {
        score = newScore;
    }
    /**
     * Determines whether the assessment has been graded.
     * @return true if the assessment has been graded
     */
    public boolean isGraded()
    {
        return score >= 0;
    }
}