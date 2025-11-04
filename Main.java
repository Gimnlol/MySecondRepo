public class Main {
    public static void main(String[] args) {
        Cache<Integer> number = new Cache<>(5);
        
        number.add(10);
        number.add(20);
        number.add(30);
        number.add(40);
        number.add(50);
        
        System.out.println("Первый элемент: " + number.getFirst());
        System.out.println("Последний элемент: " + number.getLast());
        
        System.out.println("\nВсе элементы в кэше:");
        for (int i = 0; i < 5; i++) {
            System.out.println("Элемент " + i + ": " + number.getItemByIndex(i));
        }
        
        System.out.println("\nКэш с удаленным первым элементом:");
        number.remove(10);
        for (int i = 0; i < 5; i++) {
            System.out.println("Элемент " + i + ": " + number.getItemByIndex(i));
        }

        Cache<String> empty = new Cache<>(2);
        
        System.out.println("Первый элемент пустого кэша: " + empty.getFirst());
        System.out.println("Последний элемент пустого кэша: " + empty.getLast());
        System.out.println("Элемент с индексом 0: " + empty.getItemByIndex(0));
    }
}