package Lesson_Enum.enums;

public enum Days {

    MONDAY{
        @Override
        public String lessons() {
            return "Дүйшөмбү күнү жава тилин окуйм";
        }
    },
    TUESDAY{
        @Override
        public String lessons() {
            return "Шейшемби күнү С++ тилин окуйм";
        }
    },
    WEDNESDAY{
        @Override
        public String lessons() {
            return "Шаршемби күнү Англис тилин окуйм";
        }
    },
    THURSDAY{
        @Override
        public String lessons() {
            return "Бейшемби күнү Python тилин окуйм";
        }
    },
    FRIDAY{
        @Override
        public String lessons() {
            return "Жума куну Управление Компьютер тилин окуйм";
        }
    },
    SATURDAY{
        @Override
        public String lessons() {
            return "Ишемби күнү спорт менен машыгам";
        }
    },
    SUNDAY{
        @Override
        public String lessons() {
            return "Жекшенби күнү эс алам";
        }
    };

    public abstract String lessons();
}
