public class Main {
    public static void main(String[] args) {
        Shape shape = new Shape();
        System.out.println(shape);

        Circle circle = new Circle(2.5, "blue", false);
        System.out.println(circle);
        System.out.println("Circle area = " + circle.getArea());
        System.out.println("Circle perimeter = " + circle.getPerimeter());

        Rectangle rectangle = new Rectangle(3.0, 4.5, "green", true);
        System.out.println(rectangle);
        System.out.println("Rectangle area = " + rectangle.getArea());
        System.out.println("Rectangle perimeter = " + rectangle.getPerimeter());

        Square square = new Square(5.0, "yellow", true);
        System.out.println(square);
        System.out.println("Square side = " + square.getSide());
        System.out.println("Square area = " + square.getArea());

        MyComplex c1 = new MyComplex(3, 4);
        MyComplex c2 = new MyComplex(1, -2);
        System.out.println(c1 + " + " + c2 + " = " + c1.addNew(c2));

        c1.setValue(3, 4);
        System.out.println(c1 + " - " + c2 + " = " + c1.subtractNew(c2));

        c1.setValue(3, 4);
        System.out.println(c1 + " * " + c2 + " = " + c1.multiply(new MyComplex(1, -2)));

        c1.setValue(3, 4);
        System.out.println(c1 + " / " + c2 + " = " + c1.divide(new MyComplex(1, -2)));

        c1.setValue(3, 4);
        System.out.println("conjugate(" + c1 + ") = " + c1.conjugate());

        System.out.println("\n=== Exercise 3 Model Test ===");

        Instruction instruction = new Instruction("Do 10 push-ups");
        Frequency frequency = new Frequency(3, "times per week");
        Repetition repetition = new Repetition(10);
        Set set = new Set(repetition);

        Exercise exercise = new Exercise("EX01", "Push-Ups");
        exercise.setInstructions(instruction.instruction());
        exercise.setFrequency(frequency);
        exercise.addSet(set);
        exercise.markComplete();
        System.out.println(exercise);

        DaySlot daySlot = new DaySlot(DayEnum.MONDAY, "Monday Slot");
        daySlot.addExercise(exercise);
        System.out.println(daySlot);

        Schedule schedule = new Schedule();
        schedule.addDaySlot(daySlot);
        System.out.println(schedule);

        ProgramAGG program = new ProgramAGG("P01", "Fitness Program");
        program.setDescription("A weekly beginner fitness program.");
        program.setDuration("4 weeks");
        program.addExercise(exercise);
        program.markComplete();
        System.out.println(program);
    }
}
