public class Neighborhood {

    private Integer id;
    private Neighborhood next_node;

    public Neighborhood(Vertex id_vertex){
        this.id=id_vertex.getId();
        this.next_node=null;
    }
    public Neighborhood(Vertex id_vertex, Neighborhood next_neighborhood){
        this.id=id_vertex.getId();
        this.next_node= next_neighborhood;
    }
    public Neighborhood getNext_node() {return next_node;}
    public Integer getId() {return id;}
    public void setNext_node(Neighborhood next_node) {
        this.next_node = next_node;
    }
}
