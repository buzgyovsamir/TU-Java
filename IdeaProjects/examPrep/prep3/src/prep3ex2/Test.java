package prep3ex2;
public class Test {
    public static void main(String[] args) {

        SickPatient p = new SickPatient(
                "Иван Иванов",
                "София, ул. Леге 10",
                "9901011234",
                "Диагноза: Грип.\nНазначено лечение: Парацетамол.",
                true,
                32
        );

        // Добавяме лекарства чрез cure()
        p.cure("Ибупрофен", 400);
        p.cure("Витамин С", 1000);

        // Извеждане на пациента
        p.print();
    }
}

