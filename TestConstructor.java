class Abc
{
    int a,b;
    Abc(int a,int b)
    {
        this.a=a;
        this.b=b;
    }
    void add()
    {
        System.out.println(a+b);
    }
}

class TestConstructor
{
    public static void main(String[] args) {
        Abc A1=new Abc(50,20);
        Abc B1=new Abc(500,200);
        A1.add();
        B1.add();
    }
}



