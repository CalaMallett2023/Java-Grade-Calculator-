
/**
 * Shows a course that uses weighted grading.
 * Calculates current grade, hypothetical grades, and scores needed to reach desired grades.
 */
public class WeightedCourse extends Course 
{
    /**
     * Constructs a weighted course.
     * @param courseName the name of the course 
     */
    public WeightedCourse(String courseName)
    {
        super(courseName);
    }
    /**
     * Gets the grading method.
     * @return the name of the grading method 
     */
    @Override 
    public String getGradingMethod()
    {
        return "Weighted";
    }
    /**
     * Calculates the total weight of all assessments.
     * @return the total assessment weight
     */
    public double getTotalWeight()
    {
        double totalWeight = 0;

        for (Assessment assessment : getAssessments())
        {
            totalWeight = totalWeight + assessment.getValue();
        }
        return totalWeight;
    }
    /**
     * Checks whether assessment weights total 100 percent.
     * @return true if the total weight is valid
     */
    public boolean hasValidWeights()
    {
        return Math.abs(getTotalWeight() - 100) < 0.000001;
    }
    /**
     * Calculates the current weighted grade.
     * Ungraded assessments are not included.
     * @return the current grade or -1 if no grades exists.
     */
    @Override 
    public double calculateGrade()
    {
        double weightedScore = 0;
        double gradedWeight = 0;

        for (Assessment assessment : getAssessments())
        {
            if (assessment.isGraded())
            {
                weightedScore = weightedScore
                      + assessment.getScore()
                      * assessment.getValue();

                gradedWeight = gradedWeight
                      + assessment.getValue();
            }
        }
        if (gradedWeight == 0)
        {
            return -1;
        }
        return weightedScore / gradedWeight;
    }
    /**
     * Calculates a hypothetical weighted grade without changing the actual assessment score.
     * @param index the selected assessment index
     * @param score the hypotthetical score
     * @return the projected grade or -1 for invalid input
     */
    @Override 
    public double calculateHypotheticalGrade(int index, double score)
    {
        if (index < 0 || index >= getAssessments().size()
             || !(score >= 0 && score <= 100))
        {
            return -1;
        }
        double weightedScore = 0;
        double gradedWeight = 0;

        for (int i = 0; i < getAssessments().size(); i++)
        {
            Assessment assessment = getAssessments().get(i);

            if (i == index)
            {
                weightedScore = weightedScore
                      + score * assessment.getValue();

                gradedWeight = gradedWeight 
                      + assessment.getValue();
            }
            else if (assessment.isGraded())
            {
                weightedScore = weightedScore 
                     + assessment.getScore()
                     * assessment.getValue();

                gradedWeight = gradedWeight 
                     + assessment.getValue();
            }
        }

        if (gradedWeight == 0)
        {
            return -1;
        }
        return weightedScore / gradedWeight;
    }
    /**
     * Calculates the score needed to reach a desired grade
     * when exactly one assessment remains ungraded.
     * @param targetGrade the desired final course grade
     * @return he required score, or -1 if unavailable 
     */
    @Override 
    public double calculateNeededScore(double targetGrade)
    {
        if (countUngraded() != 1 || !hasValidWeights()
             || !(targetGrade >= 0 && targetGrade <= 100))
        {
            return -1;
        }
        double weightedScore = 0;
        double remainingWeight = 0;

        for (Assessment assessment : getAssessments())
        {
            if (assessment.isGraded())
            {
                weightedScore = weightedScore 
                    + assessment.getScore()
                    * assessment.getValue();
            }
            else 
            {
                remainingWeight = assessment.getValue();
            }
        }
        if (remainingWeight == 0)
        {
            return -1;
        }
        double neededScore = (targetGrade * 100
               - weightedScore) / remainingWeight;
        
        if (neededScore < 0)
        {
            return 0;
        }
        return neededScore;
        
    }
}
