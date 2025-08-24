import java.util.List;

public class Vertex {

    private Integer id;
    private Vertex next_vertex;
    private Neighborhood neighborhood;


    public Vertex(Integer id){
        this.id=id;
        this.neighborhood=null;
        this.next_vertex=null;
    }

    public Vertex(Integer id, Vertex next_vertex){
        new Vertex(id);
        this.next_vertex=next_vertex;
        this.neighborhood=null;
    }

    public Vertex(Integer id,Vertex next_vertex, Neighborhood neighborhood){
        this.id=id;
        this.next_vertex=next_vertex;
        this.neighborhood=neighborhood;
    }

    public void setNeighborhood(Neighborhood neighborhood) {
        if(this.neighborhood==null) {
            this.neighborhood = neighborhood;
        }else{
            Neighborhood n = this.neighborhood;
            Neighborhood next = n.getNext_node();
            while(next!=null){
                n=n.getNext_node();
                next=n.getNext_node();
            }
            n.setNext_node(neighborhood);

        }
        }

    public void setNext_vertex(Vertex next_vertex) {
        this.next_vertex = next_vertex;
    }

    public Integer getId() {return id;}

    public Neighborhood getNeighborhood() {return neighborhood;}

    public Vertex getNext_vertex() {return next_vertex;}
}
