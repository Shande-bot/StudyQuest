package model;

import java.util.List;

public class Quiz {
    private Long id;
    private String title;
    private Module module;
    private List<Question> questions;

    private Quiz(){}

    public Quiz(Long id, String title, Module module, List<Question> questions) {
        this.id = id;
        this.title = title;
        this.module = module;
        this.questions = questions;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public Module getModule() {
        return module;
    }

    public void setModule(Module module) {
        this.module = module;
    }

    public List<Question> getQuestions() {
        return questions;
    }

    public void setQuestions(List<Question> questions) {
        this.questions = questions;
    }

}
