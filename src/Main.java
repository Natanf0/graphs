//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        Vertex v6 = new Vertex(6);
        Vertex v5 = new Vertex(5, v6, new Neighborhood(v6));
        Vertex v4 = new Vertex(4, v5, new Neighborhood(v6));
        Vertex v3 = new Vertex(3, v4, new Neighborhood(v4, new Neighborhood(v5)));
        Vertex v2 = new Vertex(2, v3, new Neighborhood(v4));
        Vertex v1 = new Vertex(1, v2, new Neighborhood(v2, new Neighborhood(v3 , new Neighborhood(v5))));

        v2.setNeighborhood(new Neighborhood(v1));
        v3.setNeighborhood(new Neighborhood(v1));
        v4.setNeighborhood(new Neighborhood(v3));
        v5.setNeighborhood(new Neighborhood(v3));
        v6.setNeighborhood(new Neighborhood(v4));

        printer(v1);
    }

    static void printer(Vertex headNode){
        Vertex vertex = headNode;
        Neighborhood neighborhood;
        while(vertex!=null){
            System.out.print("Vertex ID = "+vertex.getId() +" | ");
            neighborhood= vertex.getNeighborhood();
            while(neighborhood!=null){
                System.out.print(neighborhood.getId()+" ");
                neighborhood=neighborhood.getNext_node();
            }
            System.out.println();
            vertex=vertex.getNext_vertex();
        }
    }
}