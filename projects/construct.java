class a{
    int x;
    a(int x)
    {
        this.x=x;
        System.out.println("value of x is " +x);
    }
}

class b extends a{
    int x;
    b(int x)
    {
        super(9);
        this.x=x;
        System.out.println("value of x in derived class constructor is "+x);
    }
}
class construct 
{
    public static void main(String[] args) {
        b p1= new b(78);

    }
}