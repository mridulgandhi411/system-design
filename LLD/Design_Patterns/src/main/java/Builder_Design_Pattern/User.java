package Builder_Design_Pattern;

import lombok.Getter;

@Getter
public class User {
    private String name; //mandatory
    private int age;  //mandatory
    private String email; //optional
    private String phoneNo; //optional
    private String girlfriendName; //optional

    private User(UserBuilder userBuilder) {
        this.name =  userBuilder.name;
        this.age = userBuilder.age;
        this.email = userBuilder.email;
        this.phoneNo = userBuilder.phoneNo;
        this.girlfriendName = userBuilder.girlfriendName;
    }

    //Optional chatgpt learning - to eliminate using new operator in client code
    public static UserBuilder builder(String name, int age) {
        return new UserBuilder(name, age);
    }


    public static class UserBuilder {
        private String name; //mandatory
        private int age;  //mandatory
        private String email; //optional
        private String phoneNo; //optional
        private String girlfriendName; //optional
        public UserBuilder(String name, int age) {
            this.name = name;
            this.age = age;
        }

        public UserBuilder setEmail(String email) {
            this.email = email;
            return (this);
        }

        public UserBuilder setPhoneNo(String phoneNo) {
            this.phoneNo = phoneNo;
            return (this);
        }

        public UserBuilder setGirlfriendName(String girlfriendName) {
            this.girlfriendName = girlfriendName;
            return (this);
        }

        public User build() {
            return new User(this);
        }
    }
}
