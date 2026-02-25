package listClass;

public class list  <T>{
    T[] array;
    int size = 0;
    int capacity;

    public list(int capacity) {
        this.capacity = capacity;
        this.array = (T[]) new Object[this.capacity];
        this.capacity = 10;
        this.array  = (T[]) new Object[this.capacity];

    }
    public int size(){
        return this.size;
    }
    public int capacity(){
        return this.capacity;
    }
    public void add(T data){
        if (this.size == this.capacity) {
            this.capacity = capacity * 2;
            T[] newArray = (T[]) new Object[this.capacity];
            for (int i = 0; i < this.size; i++) {
                newArray[i] = array[i];
            }
        }
        this.array[size] = data;
        this.size++;
    }
    public T get(int index){
        if( index < 0 || index >= size){
            return null;
        }else{
            return array[index];
        }
    }
    public String toString(){
        String str = "[";
        for(int i = 0; i < size; i++){
            str += array[i];
            if( i < size  - 1){
                str += ", ";
            }
        }
        str += "]";
        return str;
    }

    public static void main(String[] args) {
        list<Integer> sayilar = new list<>(3);

        sayilar.add(10);
        sayilar.add(20);
        sayilar.add(30);
        sayilar.add(40);

        System.out.println(sayilar.toString());
        System.out.println("Boyut :" + sayilar.size());
        System.out.println("2. eleman : " + sayilar.get(1));
    }

}


