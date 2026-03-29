package Ex10_2;

public class Books {
    private String name;
    private String author;
    private  int year;
    private String searchName;

    public Books(String name, String author, int year) {
        this.name = name;
        this.author = author;
        this.year = year;
    }

    public Books(String searchName) {
        this.searchName = searchName;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public int getYear() {
        return year;
    }

    public void setYear(int year) {
        this.year = year;
    }

    public String getSearchName() {
        return searchName;
    }

    public void setSearchName(String searchName) {
        this.searchName = searchName;
    }

    @Override
    public String toString() {
        return "Tên Sách :" + name + ", Tên Tác Giả :" + author +", Năm Xuất Bản :" + year;
    }
}
