import br.com.dio.singleton.SingletonLazyHolder;

public static void main(String[] args) {

    SingletonLazyHolder LazyHolder = SingletonLazyHolder.getInstancia();
    System.out.println(LazyHolder);
    LazyHolder = SingletonLazyHolder.getInstancia();
    System.out.println(LazyHolder);

}