import java.awt.EventQueue;

void main(String[] args) {
    EventQueue.invokeLater(new Runnable() {
        @Override
        public void run() {
            new PPO();
            new LayoutManager();
            new JPanelF();
            new JComponentF();
            new obrazki();
            new z_przyciski();
            new z_klawiatura();
            new z_mysz();
            new napisy();
        }
    });
}
