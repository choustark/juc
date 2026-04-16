package org.chou.j8stream;

import java.io.*;

/**
 * @author Axel
 * @version 1.0
 * @className SerializablefDemo
 * @description TODO
 * @date 2022/7/14 23:43
 */

class Person implements Serializable {

    private transient int age;
    private String name;
    private String sex;

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getSex() {
        return sex;
    }

    public void setSex(String sex) {
        this.sex = sex;
    }



    public static void main(String[] args) throws Exception {
        serializePerson();
        Person p = deserializePerson();
        System.out.println(p.getName()+";"+p.getAge());


    }
    private static void serializePerson() throws FileNotFoundException, IOException {
        Person person = new Person();
        person.setName("测试实例");
        person.setAge(25);
        person.setSex("male");
        ObjectOutputStream oo = new ObjectOutputStream(new FileOutputStream(
                new File("D:\\data.txt")));
        oo.writeObject(person);
        oo.close();
    }

    private static Person deserializePerson() throws IOException, Exception {
        ObjectInputStream ois = new ObjectInputStream(new FileInputStream(
                new File("D:\\data.txt")));
        Person person = (Person) ois.readObject();
        return person;
    }
}
