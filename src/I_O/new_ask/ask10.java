package I_O.new_ask;
class MiniRAF {

    private byte[] data;
    private int pointer;
    private int length;

    public MiniRAF() {
        this.data = new byte[2];
        this.pointer = 0;
        this.length = 0;
    }

    public void seek(int position) {
        if (position < 0) {
            throw new IllegalArgumentException("Invalid position");
        }
        pointer = position;
    }

    private static byte[] upgrade(int size,byte[] data){
        int newLength = size*2;
        byte[] newData = new byte[newLength];
        for (int i=0; i<size; i++){
            newData[i] = data[i];
        }
        return newData;
    }

    public int getFilePointer(){
        return pointer;
    }

    public int length(){
        return length;
    }

    public int read(){
        if(pointer < length){
            return data[pointer++]& 0xFF;
        }
        return -1;
    }

    public void write(int value) {
        while (pointer >= data.length) {
            data = upgrade(data.length, data);
        }

        data[pointer++] = (byte) value;
        length = Math.max(length, pointer);
    }
}

public class ask10 {
    public static void main(String[] args) {
        MiniRAF raf = new MiniRAF();

        raf.write(10);
        raf.write(20);
        raf.write(30);

        raf.seek(1);
        raf.write(99);

        raf.seek(0);

        System.out.println(raf.read()); // 10
        System.out.println(raf.read()); // 99
        System.out.println(raf.read()); // 30
        System.out.println(raf.read());// -1
    }
}
