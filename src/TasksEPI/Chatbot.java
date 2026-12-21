package TasksEPI;
//chatbot class
class Chatbot {

    // Common variables
    private int botId;
    private String botName;
    private String version;
    private String developerName;
    private String apiKey;

    // Constructor
    public Chatbot(int botId, String botName, String version,
                   String developerName, String apiKey) {

        this.botId = botId;
        this.botName = botName;
        this.version = version;
        this.developerName = developerName;
        this.apiKey = apiKey;
    }

    // Getters and Setters
    public int getBotId() {
        return botId;
    }

    public void setBotId(int botId) {
        this.botId = botId;
    }

    public String getBotName() {
        return botName;
    }

    public void setBotName(String botName) {
        this.botName = botName;
    }

    public String getVersion() {
        return version;
    }

    public void setVersion(String version) {
        this.version = version;
    }

    public String getDeveloperName() {
        return developerName;
    }

    public void setDeveloperName(String developerName) {
        this.developerName = developerName;
    }

    // API key is accessed only through controlled methods
    public String getApiKey() {
        return apiKey;
    }

    public void setApiKey(String apiKey) {
        this.apiKey = apiKey;
    }

    // Display method
    public void displayDetails() {
        System.out.println("Bot ID: " + botId);
        System.out.println("Bot Name: " + botName);
        System.out.println("Version: " + version);
        System.out.println("Developer Name: " + developerName);
    }

    // Response generation method
    public void generateResponse(String prompt) {
        System.out.println("General chatbot response: " + prompt);
    }
}

// Child class 1
class CustomerSupportBot extends Chatbot {

    public CustomerSupportBot(int id, String name, String version,
                              String developer, String key) {
        super(id, name, version, developer, key);
    }

    @Override
    public void generateResponse(String prompt) {
        System.out.println("Customer Support Bot Response:");
        System.out.println("Thank you for contacting us. How can I help you?");
    }
}

// Child class 2
class CodeAssistantBot extends Chatbot {

    public CodeAssistantBot(int id, String name, String version,
                             String developer, String key) {
        super(id, name, version, developer, key);
    }

    @Override
    public void generateResponse(String prompt) {
        System.out.println("Code Assistant Bot Response:");
        System.out.println("Here is the solution to your coding query.");
    }
}

// Child class 3
class HealthcareBot extends Chatbot {

    public HealthcareBot(int id, String name, String version,
                         String developer, String key) {
        super(id, name, version, developer, key);
    }

    @Override
    public void generateResponse(String prompt) {
        System.out.println("Healthcare Bot Response:");
        System.out.println("I can provide general health information. Please consult a qualified doctor for medical advice.");
    }
}

// Main class
class Main {
    public static void main(String[] args) {
        Chatbot c;
        // Customer Support Bot
        c = new CustomerSupportBot(101, "Customer Support Bot",
                "1.0", "Pooja", "KEY123");

        c.displayDetails();
        c.generateResponse("I need help with my order.");

        System.out.println();

        // Code Assistant Bot
        c = new CodeAssistantBot(102, "Code Assistant Bot",
                "2.0", "Pooja", "KEY456");

        c.displayDetails();
        c.generateResponse("Write a Java program.");

        System.out.println();

        // Healthcare Bot
        c = new HealthcareBot(103, "Healthcare Bot",
                "1.5", "Pooja", "KEY789");

        c.displayDetails();
        c.generateResponse("I need general health information.");
    }
}