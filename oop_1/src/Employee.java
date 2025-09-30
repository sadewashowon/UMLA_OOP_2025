public class Employee {

    String name;
    int age;
    String gender;
    String hobby;

    public Employee(){
        this.name = "Pegawai Kontrak";
        this.age = 17;
        this.gender = "Male";
        this.hobby = "Mancing";
    }

    public Employee(String input, String type){
        if (type.equals("name"))
        {
            this.name = input;
        } else{
            this.hobby = input;
        }
    }

//    public Employee(String hobby, String name){
//        this.hobby = hobby;
//    }

    // access modifiers
    public void setName(String name) {
        this.name = name;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

    public void setHobby(String hobby) {
        this.hobby = hobby;
    }

    public int getAge() {
        return age;
    }

    public String getGender() {
        return gender;
    }

    public String getHobby() {
        return hobby;
    }

    public String getName() {
        return name;
    }
}
