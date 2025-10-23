package com.learning.springboot01.pojo;

public class Emp {
    private String name;
    private Integer age;
    private String gender;
    // 添加文字表示字段
    private String ageText;
    private String genderText;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Integer getAge() {
        return age;
    }

    public void setAge(Integer age) {
        this.age = age;
    }

    public String getGender() {
        return gender;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

    public String getAgeText() {
        return ageText;
    }

    public void setAgeText(String ageText) {
        this.ageText = ageText;
    }

    public String getGenderText() {
        return genderText;
    }

    public void setGenderText(String genderText) {
        this.genderText = genderText;
    }

    @Override
    public String toString() {
        return "Emp{" +
                "name='" + name + '\'' +
                ", age=" + age +
                ", ageText='" + ageText + '\'' +
                ", gender='" + gender + '\'' +
                ", genderText='" + genderText + '\'' +
                '}';
    }
}