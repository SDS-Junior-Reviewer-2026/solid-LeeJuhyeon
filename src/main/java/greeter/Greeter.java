package greeter;

import java.util.Objects;

public class Greeter {
    Factory factory;
    String formality;

    public Greeter() {
        factory = new Factory();
        formality = "";
    }

    public String greet() {
        return factory.create(formality).greet();
    }

    public void setFormality(String formality) {
        this.formality = formality;
    }
}

class Factory {
    public GreeterString create(String formality){
        if (Objects.equals(formality, "formal")) {
            return new Formal();
        } else if (Objects.equals(formality, "casual")) {
            return new Casual();
        } else if (Objects.equals(formality, "intimate")) {
            return new Intimate();
        } else {
            return new Normal();
        }
    }
}


interface GreeterString {
    String greet();
}

class Normal implements GreeterString {
    public String greet = "Hello.";

    @Override
    public String greet() {
        return this.greet;
    }
}

class Formal implements GreeterString {
    public String greet = "Good evening, sir.";

    @Override
    public String greet() {
        return this.greet;
    }
}

class Casual  implements GreeterString {
    public String greet = "Sup bro?";

    @Override
    public String greet() {
        return this.greet;
    }
}

class Intimate implements GreeterString  {
    public String greet = "Hello Darling!";

    @Override
    public String greet() {
        return this.greet;
    }
}