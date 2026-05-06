package za.ac.cput.ordersystem.domain;

import jakarta.persistence.Embeddable;

@Embeddable
public class Name {
    private String firstName;
    private String lastName;

    protected Name() {}
    private Name(Builder builder) {
        this.firstName = builder.firstName;
        this.lastName = builder.lastName;
    }

    public String getFirstName() { return firstName; }
    public String getLastName() { return lastName; }

    public static class Builder {
        private String firstName;
        private String lastName;

        public Builder setFirstName(String firstName) {
            this.firstName = firstName;
            return this;
        }

        public Builder setLastName(String lastName) {
            this.lastName = lastName;
            return this;
        }

        public Name build() {
            if (firstName == null || firstName.isEmpty()) return null;
            if (lastName == null || lastName.isEmpty()) return null;
            return new Name(this);
        }
    }
}
