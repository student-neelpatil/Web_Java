import java.lang.annotation.Inherited;

import javax.annotation.processing.Generated;

@Entity
@Table(name="student")
public class student {

    @Id
    @GeneratedValue(Strategy=GenerationType.IDENTITY)
    Long id;

    @Column(name="name")
    private String name;

    @Column(name="age")
    private int age;

    public student(String name, int age) {
        this.name = name;
        this.age = age;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    @Override
    public String toString() {
        return "student [name=" + name + ", age=" + age + ", toString()=" + super.toString() + "]";
    }

    
}

    

