package app;

public class Main {

    public static void main(String[] args) {
        Printer printer = new ConsolePrinter();

        Printer.Message message1 = new Printer.Message("Привіт усім!", "Іван");
        Printer.Message message2 = new Printer.Message("Це анонімне повідомлення", null);
        Printer.Message message3 = new Printer.Message(null, null);
        Printer.Message message4 = new Printer.Message("Ще одне повідомлення", "");
        Printer.Message message5 = new Printer.Message("", "");

        printer.print(message1);
        printer.print(message2);
        printer.print(message3);
        printer.print(message4);
        printer.print(message5);
    }
}

interface Printer {

    void print(Message message);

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
}

class ConsolePrinter implements Printer {

    @Override
    public void print(Message message) {
        if (isEmpty(message.getText()) && isEmpty(message.getSender())) {
            Runnable emptyMessageHandler = new Runnable() {
                @Override
                public void run() {
                    System.out.println("Опрацьовується пусте повідомлення від анонімного користувача...");
                }
            };
            emptyMessageHandler.run();
        } else if (isEmpty(message.getSender())) {
            System.out.println("Анонімний користувач відправив повідомлення: " + safeText(message.getText()));
        } else {
            System.out.println("Користувач " + message.getSender() +
                    " відправив повідомлення: " + safeText(message.getText()));
        }
    }

    private boolean isEmpty(String value) {
        return value == null || value.trim().isEmpty();
    }

    private String safeText(String text) {
        return text == null ? "" : text;
    }
}