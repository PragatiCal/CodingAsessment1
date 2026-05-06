import java.util.*;

class Post {
    private int id;
    private String postBy;
    private String postDate;
    private String postDetails;

    public Post(int id, String postBy, String postDate, String postDetails) {
        this.id = id;
        this.postBy = postBy;
        this.postDate = postDate;
        this.postDetails = postDetails;
    }

    public int getId() {
        return id;
    }

    public String getPostBy() {
        return postBy;
    }

    public String getPostDate() {
        return postDate;
    }

    public String getPostDetails() {
        return postDetails;
    }
}

class PostService {

    private List<Post> posts;

    public PostService(List<Post> posts) {
        this.posts = posts;
    }

    public void getPostsUploaded(int page, int size) {

        int start = (page - 1) * size;
        int end = Math.min(start + size, posts.size());

        if (start >= posts.size()) {
            System.out.println("No posts available.");
            return;
        }

        System.out.println("\nPosts Returned:\n");

        for (int i = start; i < end; i++) {
            Post p = posts.get(i);

            System.out.println("{");
            System.out.println("\"id\": " + p.getId() + ",");
            System.out.println("\"postBy\": \"" + p.getPostBy() + "\",");
            System.out.println("\"postDate\": \"" + p.getPostDate() + "\",");
            System.out.println("\"postDetails\": \"" + p.getPostDetails() + "\"");
            System.out.println("}");
            System.out.println();
        }
    }
}

public class Problem3{
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        List<Post> postList = new ArrayList<>();

        System.out.print("Enter number of posts: ");
        int n = sc.nextInt();
        sc.nextLine();

        for (int i = 0; i < n; i++) {

            System.out.println("\nEnter details for post " + (i + 1));

            System.out.print("Enter Post ID: ");
            int id = sc.nextInt();
            sc.nextLine();

            System.out.print("Enter Post By: ");
            String postBy = sc.nextLine();

            System.out.print("Enter Post Date: ");
            String postDate = sc.nextLine();

            System.out.print("Enter Post Details: ");
            String postDetails = sc.nextLine();

            postList.add(new Post(id, postBy, postDate, postDetails));
        }

        System.out.print("\nEnter page number: ");
        int page = sc.nextInt();

        System.out.print("Enter page size: ");
        int size = sc.nextInt();

        PostService service = new PostService(postList);

        service.getPostsUploaded(page, size);

        sc.close();
    }
}