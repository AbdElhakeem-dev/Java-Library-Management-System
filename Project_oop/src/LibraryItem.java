
    public abstract class LibraryItem {

        private static int nextId = 1;

        private final int id;
        private String title;
        private boolean borrowed;

        public LibraryItem(String title) {
            this.id = nextId++;
            this.title = title;
            this.borrowed = false;
        }

        public int getId() {
            return id;
        }

        public String getTitle() {
            return title;
        }

        public void setTitle(String title) {
            this.title = title;
        }

        public boolean isBorrowed() {
            return borrowed;
        }

        public void setBorrowed(boolean borrowed) {
            this.borrowed = borrowed;
        }

        public abstract String getDetails();

        public abstract double calculateLateFee(int daysLate);

        @Override
        public String toString() {
            return getDetails() +
                    (borrowed ? " | Borrowed" : " | Available");
        }
    }



