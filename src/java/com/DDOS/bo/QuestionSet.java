/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.DDOS.bo;

/**
 *
 * @author PDG001
 */
public class QuestionSet 
{
    private int queid;
    private String question,answer;

    /**
     * @return the queid
     */
    public int getQueid() {
        return queid;
    }

    /**
     * @param queid the queid to set
     */
    public void setQueid(int queid) {
        this.queid = queid;
    }

    /**
     * @return the question
     */
    public String getQuestion() {
        return question;
    }

    /**
     * @param question the question to set
     */
    public void setQuestion(String question) {
        this.question = question;
    }

    /**
     * @return the answer
     */
    public String getAnswer() {
        return answer;
    }

    /**
     * @param answer the answer to set
     */
    public void setAnswer(String answer) {
        this.answer = answer;
    }
    
}
