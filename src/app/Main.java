package app;

public class Main {

    public static void main(String[] args) {
        Printer printer = new ConsolePrinter();

        ConsolePrinter.Message message1 = new ConsolePrinter.Message("Привіт усім!", "Іван");
        ConsolePrinter.Message message2 = new ConsolePrinter.Message("Це анонімне повідомлення", null);
        ConsolePrinter.Message message3 = new ConsolePrinter.Message(null, null);

        printer.print(message1);
        printer.print(message2);
        printer.print(message3);
    }
}

interface Printer {
    void print(ConsolePrinter.Message message);
}

class ConsolePrinter implements Printer {

    public static class Message {
        private String text;
        private String sender;

        public Message(String text, String sender) {
            this.text = text;
            this.sender = sender;
        }

        public String getText() {
            return text;
        }

        public void setText(String text) {
            this.text = text;
        }

        public String getSender() {
            return sender;
        }

        public void setSender(String sender) {
            this.sender = sender;
        }
    }

    @Override
    public void print(Message message) {
        if (message.getText() == null && message.getSender() == null) {
            Runnable emptyMessageHandler = new Runnable() {
                @Override
                public void run() {
                    System.out.println("Опрацьовується пусте повідомлення від анонімного користувача...");
                }
            };
            emptyMessageHandler.run();
        } else if (message.getSender() == null || message.getSender().isEmpty()) {
            System.out.println("Анонімний користувач відправив повідомлення: " + message.getText());
        } else {
            System.out.println("Користувач " + message.getSender()
                    + " відправив повідомлення: " + message.getText());
        }
    }
}