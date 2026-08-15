public class Main {
    public static void main(String[] args) {

        Product productOne = new Product("Apple", 1.99, 100);

        System.out.println("Product name : " + productOne.name);

        productOne.buy(12);
        productOne.sell(3);
        System.out.println("Product stock : " + productOne.price);




        // ============================================================
        // JAVA TYPE-LARI
        // Java-da 2 əsas qrup var:
        //   1) Primitive types  — dəyər birbaşa yaddaşda saxlanır
        //   2) Reference types  — dəyər heap-də saxlanır, dəyişən isə
        //                         o obyektə istinad (ünvan) saxlayır
        // ============================================================


        // ------------------------------------------------------------
        // 1) PRIMITIVE TYPES (8 ədəddir)
        // ------------------------------------------------------------

        // byte  — 8 bit, aralıq: -128 ... 127
        // Kiçik tam ədədlər üçün (məs: yaş, status kodu)
//         byte age = 25;
//         System.out.println("byte  age = " + age);

//         // short — 16 bit, aralıq: -32_768 ... 32_767
//         short year = 2026;
//         System.out.println("short year = " + year);

//         // int   — 32 bit, aralıq: təxminən -2 milyard ... +2 milyard
//         // Ən çox istifadə olunan tam ədəd tipi (default integer)
//         int salary = 2500;
//         System.out.println("int   salary = " + salary);

//         // long  — 64 bit, çox böyük tam ədədlər
//         // Sonda L yazmaq lazımdır, yoxsa int sayılır
//         long population = 8_000_000_000L;
//         System.out.println("long  population = " + population);

//         // float  — 32 bit kəsr ədəd
//         // Sonda F yazmaq lazımdır, yoxsa double sayılır
//         float price = 19.99F;
//         System.out.println("float  price = " + price);

//         // double — 64 bit kəsr ədəd (default decimal)
//         // Daha dəqiqdir, real həyatda adətən double istifadə olunur
//         double pi = 3.141592653589793;
//         System.out.println("double pi = " + pi);

//         // char — tək simvol, Unicode (16 bit)
//         // Tək dırnaq: 'A'   (String isə "A" — qoşa dırnaq)
//         char grade = 'A';
//         System.out.println("char   grade = " + grade);

//         // boolean — yalnız true və ya false
//         boolean isStudent = true;
//         System.out.println("boolean isStudent = " + isStudent);


//         // ------------------------------------------------------------
//         // 2) REFERENCE TYPES
//         // Primitive deyil: class, interface, array, enum, String
//         // Dəyişən obyektin özünü yox, ünvanını saxlayır.
//         // Default dəyər: null
//         // ------------------------------------------------------------

//         // String — mətn. Primitive DEYİL, class-dır.
//         // Qoşa dırnaqla yazılır. Dəyişməzdir (immutable).
//         String name = "Chingiz";
//         System.out.println("String name = " + name);

//         // Array — eyni tipdən bir neçə dəyər
//         int[] scores = {90, 85, 100};
//         System.out.println("array  ilk element = " + scores[0]);

//         // Wrapper class-lar — primitive-lərin object versiyası
//         // byte → Byte, int → Integer, char → Character və s.
//         // Collections (List, Map) yalnız object qəbul edir,
//         // ona görə wrapper lazımdır. Autoboxing avtomatik çevirir.
//         Integer boxedInt = salary;          // int → Integer (autoboxing)
//         int unboxed = boxedInt;             // Integer → int (unboxing)
//         System.out.println("Integer boxedInt = " + boxedInt);
//         System.out.println("int unboxed = " + unboxed);

//         // Enum — məhdud, sabit dəyərlər toplusu
//         Day today = Day.FRIDAY;
//         System.out.println("enum  today = " + today);

//         // Class / Object — öz tipimizi yaradırıq
//         Person person = new Person("Chingiz", 25);
//         System.out.println("object person = " + person.name + ", " + person.age);


//         // ------------------------------------------------------------
//         // 3) QISA FƏRQLƏR
//         // ------------------------------------------------------------
//         // Primitive          | Reference
//         // -------------------+---------------------------
//         // Kiçik hərf         | Böyük hərf (adətən)
//         // int, boolean       | String, Integer, Person
//         // Dəyər saxlayır     | Ünvan (reference) saxlayır
//         // null ola bilməz    | null ola bilər
//         // == dəyəri müqayisə | == ünvanı müqayisə edir
//         //                    | .equals() məzmunu müqayisə edir
//         //
//         // Default integer tipi: int
//         // Default kəsr tipi:    double
//         // String + primitive:   avtomatik String-ə çevrilir
//         // ------------------------------------------------------------
//     }
// }

// // Enum nümunəsi — yalnız bu dəyərlərdən biri ola bilər
// enum Day {
//     MONDAY, TUESDAY, WEDNESDAY, THURSDAY, FRIDAY, SATURDAY, SUNDAY
// }

// // Sadə class nümunəsi — reference type
// class Person {
//     String name;
//     int age;

//     Person(String name, int age) {
//         this.name = name;
//         this.age = age;
//    
}
}
