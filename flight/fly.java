
import java.util.*;

class Flight {

    int fid;
    String name;
    int availabet = 50;
    int price = 5000;
    int ticketssold = 0;

    public Flight(int id, String name) {
        this.fid = id;
        this.name = name;
    }

    void book(int numtickets, int pid, int fid, ArrayList<Flight> flightdetails) {
        if (numtickets <= availabet) {
            ticketssold += numtickets;
            System.out.println("BOOKED SUCCESSFULLY !");
            System.out.println("passenger Id : " + pid + "flight id : " + fid + "price : " + numtickets * price);
            for (Flight f : flightdetails) {
                if (fid == f.fid) {
                    f.availabet -= numtickets;
                    f.price += numtickets * 200;
                    break;
                }
            }
        } else {
            System.out.println("no tickets");
        }
    }
}

class booking {

    int bookid;
    int passid;
    int numofticket = 0;
    int flightid;

    booking(int bookid, int passid, int numofticket, int flightid) {
        this.bookid = bookid;
        this.passid = passid;
        this.numofticket = numofticket;
        this.flightid = flightid;
    }

    public static void cancel(int bokid, ArrayList<booking> bookingdet, ArrayList<Flight> flightdetails) {

        int index = -1;
        for (int i = 0; i < bookingdet.size(); i++) {
            booking bin = bookingdet.get(i);
            if (bin.bookid == bokid) {
                index = i;
                break;
            }
        }
        int flid;
        boolean found = false;
        booking bct = null;
        for (booking b : bookingdet) {
            if (b.bookid == bokid) {
                found = true;
                bct = b;
                break;
            }
        }
        if (!found) {
            System.out.println("book id not found");
        }
        for (Flight f : flightdetails) {

            if (f.fid == bct.flightid) {

                f.availabet += bct.numofticket;
                f.price -= bct.numofticket * 200;
                System.out.println("Amount" + f.price * bct.numofticket + "refunded");
                break;
            }
        }

        bookingdet.remove(index);
    }
}

public class fly {

    public static void main(String[] args) {

        Scanner scan = new Scanner(System.in);
        int boi = 0;
        int n;

        Flight f1 = new Flight(1, "air india");
        Flight f2 = new Flight(2, "boeing");
        Flight f3 = new Flight(3, "tata");

        ArrayList<Flight> flightdetails = new ArrayList<>();
        ArrayList<booking> bookingdetails = new ArrayList<>();

        flightdetails.add(f1);
        flightdetails.add(f2);
        flightdetails.add(f3);

        while (true) {
            System.out.println("1.book tickets");
            System.out.println("2.cancel tickets");
            System.out.println("3.print");

            System.out.println("4.exit");
            System.out.println("enter choice");
            n = scan.nextInt();

            if (n == 1) {
                System.out.println("enter the passenger ID");
                int pasid = scan.nextInt();
                System.out.println("Enter the flight  id to book(1,2,3)");
                int fi = scan.nextInt();
                Flight bookf = null;
                for (Flight bf : flightdetails) {
                    if (fi == bf.fid) {
                        bookf = bf;
                    }
                }

                System.out.println("flight id :" + bookf.fid + "     name : " + bookf.name + "     available tickets:" + bookf.availabet + "     price:" + bookf.price);
                System.out.println("Enter numbers tickets to book");
                int nt = scan.nextInt();
                bookf.book(nt, pasid, bookf.fid, flightdetails);
                boi++;
                booking b1 = new booking(boi, pasid, nt, bookf.fid);
                bookingdetails.add(b1);

            } else if (n == 2) {
                System.out.println("enter the booking ID");
                int boid = scan.nextInt();
                booking.cancel(boid, bookingdetails, flightdetails);
            } else if (n == 3) {
                for (Flight f : flightdetails) {
                    System.out.println("flight id :" + f.fid + "     name : " + f.name + "     available tickets:" + f.availabet + "     price:" + f.price);
                }
                System.out.println();

                for (booking bo : bookingdetails) {
                    System.out.println("BookingsId : " + bo.bookid + "pass id : " + bo.passid + " number of tickets : " + bo.numofticket + "flight id : " + bo.flightid);
                }
            } else if (n == 4) {
                break;
            }
        }

    }

}
