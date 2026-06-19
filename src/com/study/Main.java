package com.study;
import java.util.Scanner;
import java.util.ArrayList;
public class Main {
    static ArrayList<Student> list = new ArrayList<>();
    static Scanner sc = new Scanner(System.in);
    private static void addStudent() {
        System.out.print("请输入学生姓名：");
        String name = sc.next();
        System.out.print("请输入学生成绩：");
        int score = sc.nextInt();
        list.add(new Student(name, score));
        System.out.println("添加成功！");
    }
    private static void showAllStudents(){
        if(list.isEmpty()){
            System.out.println("当前没有学生信息！");
            return;
        }
        for(Student s : list){
            System.out.println(s);
        }
    }
    private static void sortByScore(){
        if(list.isEmpty()){
            System.out.println("当前没有学生信息！");
            return;
        }
        list.sort((a,b)->b.getScore()-a.getScore());
        System.out.println("按成绩排名：");
        showAllStudents();
    }
    private static void calculateAverageScore(){
        if(list.isEmpty()){
            System.out.println("当前没有学生信息！");
            return;
        }
        int sum = 0;
        for(Student s : list){
            sum += s.getScore();
        }
        double average = (double)sum/list.size();
        System.out.println("平均成绩为：" + average);
    }
    private static void findMaxMinScore(){
        if(list.isEmpty()){
            System.out.println("当前没有学生信息！");
            return;
        }
        Student max = list.get(0);
        Student min = list.get(0);
        for(Student s : list){
            if(s.getScore() > max.getScore()){max = s;}
            if(s.getScore() < min.getScore()){min = s;}
        }
        System.out.println("最高分为：" + max);
        System.out.println("最低分为：" + min);
    }
    private static void deleteStudent(){
        if(list.isEmpty()){
            System.out.println("当前没有学生信息！");
            return;
        }
        System.out.print("请输入要删除的学生姓名：");
        String name = sc.next();
        for(int i = 0; i < list.size(); i++){
            if(list.get(i).getName().equals(name)){
                list.remove(i);
                System.out.println("删除成功！");
                return;
            }
        }
        System.out.println("未找到该学生！");
    }
    public static void main(String[] args) {
        while (true) {
            System.out.println("=================================");
            System.out.println("     学生成绩管理系统");
            System.out.println("=================================");
            System.out.println("1. 添加学生");
            System.out.println("2. 查看所有学生");
            System.out.println("3. 按成绩排名");
            System.out.println("4. 计算平均分");
            System.out.println("5. 最高分和最低分");
            System.out.println("6. 删除学生");
            System.out.println("7. 退出");
            System.out.println("=================================");
            System.out.print("请输入操作编号：");
            int choice = sc.nextInt();
            switch (choice) {
                case 1:
                    addStudent();
                    break;
                case 2:
                    showAllStudents();
                    break;
                case 3:
                    sortByScore();
                    break;
                case 4:
                    calculateAverageScore();
                    break;
                case 5:
                    findMaxMinScore();
                    break;
                case 6:
                    deleteStudent();
                    break;
                case 7:
                    System.out.println("谢谢使用！");
                    return;
                default:
                    System.out.println("输入错误，请重新输入！");
                    break;
                           }
        }
    }
}
