package app;

interface Advisor {
    void advise(Day day);
}

class DayAdvisor implements Advisor {

    @Override
    public void advise(Day day) {
        switch (day) {
            case MONDAY:
            case TUESDAY:
            case WEDNESDAY:
            case THURSDAY:
                System.out.println("Будьте продуктивними на роботі: плануйте день, виконуйте пріоритетні завдання та не відволікайтеся.");
                break;
            case FRIDAY:
                System.out.println("Happy Friday!");
                break;
            case SATURDAY:
            case SUNDAY:
                System.out.println("Рекомендую відвідати парк, кінотеатр, музей або провести час на природі.");
                break;
            default:
                System.out.println("Невідомий день.");
        }
    }
}
