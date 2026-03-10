public class TeachingWerewolfGame{
    static class player{

        private int id;
        private String role;
        private boolean alive;

        public player() {
            this.id = id;
            this.role = role;
            this.alive = alive;
        }
    }
    public int getid(){
        return id;
    }

    public String getrole(){
        return role;
    }

    public boolean isalive(){
        return alive;
    }

    public void kill(){
        alive = false;
    }

    public String getPlayerInfo() {
       if (alive) {
           return "player " + id + "[Alive]" ;
       } 
       else {
            return "player " + id + "[Dead] " ;
        }
    }

    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        Random rand = new Random();
        System.out.println("wolfGame");
        System.out.println("Enter number of players: ");
        int n = sc.nextInt();
        sc.nextLine();

        while (n < 4 || n > 10){
            System.out.println("Invalid number of players. Please enter a number between 4 and 10: ");
            n = sc.nextInt();
            sc.nextLine();
        }
    }

    player[] players = new player[n];
    int wolfIndex = rand.nextInt(n);

    for (int i = 0; i < n; i++) {
        if (i == wolfIndex) {
            players[i] = new player(i, "Werewolf");
        } else {
            players[i] = new player(i, "Villager");
        }
        System.out.println();
        System.out.print("role assignment.");
        System.out.print("Each player take turn to role.");

        for(int i = 0; i < n; i++) {
            System.out.println();
            System.out.println("Player " + (i+1) + ", Please Enter:");
            sc.nextLine();
            System.out.println("Your Role :" + players[i].getrole());
            System.out.print("Memorize your role, then turn .");
            sc.nextLine();
            for (int line = 0;line <30 ;line++){
                System.out.printin();
            }
        }
        boolean gameOver = false;
        int round = 1;

        while (!gameOver) {
            System.out.println("Round " + round);
            System.out.println("Night falls. werewolf wakes up.");
            int aliveWereWolf = findAliveWereWolf(players);
            if (allivewerewolf ! + -1){
                System.out.println("werewolf is your tern.")
                System.out.println("Alive players")
                printAlivePlayers(players);

                int target = -1;
                while (true) {
                    System.out.println("choose a player to kill");
                    if (sc.hasNext()){
                        tsrgetId = nextInt();
                        System.out.println();
                        if(sc.hasNext()){
                            target = sc.nextInt();
                        }
                        System.out.println();
                        if(IsVaildTarget(target, players[aliveWereWolf])){
                        }
                    }
                    players[targetId-1]kill();
                    System.out.println("night results: player"+ targetId +)
                    
                }
            }
        }
     } 
}
