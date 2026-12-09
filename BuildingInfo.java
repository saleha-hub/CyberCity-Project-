import java.awt.Color;
import java.util.ArrayList;
import java.util.List;

public class BuildingInfo {
    public String name;
    public String attack;
    public String severity;
    public int x;
    public int y;
    public Color glow;
    public boolean attacked = false;
    public int completed = 0;
    public Question[] questions;

    public BuildingInfo(String name, String attack, String severity, int x, int y, Color glow, Question[] questions) {
        this.name = name;
        this.attack = attack;
        this.severity = severity;
        this.x = x;
        this.y = y;
        this.glow = glow;
        this.questions = questions;
    }

    public static List<BuildingInfo> createDefaultBuildings() {
        List<BuildingInfo> list = new ArrayList<>();

        list.add(new BuildingInfo("CYBER BANK", "SQL Injection", "CRITICAL", 220, 175, new Color(0, 220, 255), new Question[]{
                new Question("How do you stop SQL Injection in login forms?", new String[]{"Use Prepared Statements", "Disable database logs", "Use HTTP instead of HTTPS"}, 0),
                new Question("Which input practice protects database queries?", new String[]{"Trust all user strings", "Validate and sanitize input", "Store passwords in plain text"}, 1),
                new Question("What principle limits database damage if breached?", new String[]{"Admin access for all", "Least Privilege Principle", "Open public ports"}, 1)
        }));

        list.add(new BuildingInfo("POWER GRID", "DDoS Flood", "HIGH", 640, 175, new Color(255, 190, 50), new Question[]{
                new Question("What is the first step to mitigate a DDoS flood?", new String[]{"Enable rate limiting & WAF", "Turn off all backups", "Share server IP publicly"}, 0),
                new Question("Which service absorbs massive volumetric traffic?", new String[]{"Telnet", "CDN / Anycast scrubbing", "Local USB drive"}, 1),
                new Question("How do you block malicious botnet IP ranges?", new String[]{"Firewall traffic filtering", "Disable antivirus", "Increase screen brightness"}, 0)
        }));

        list.add(new BuildingInfo("DATA VAULT", "Ransomware", "CRITICAL", 1060, 175, new Color(180, 90, 255), new Question[]{
                new Question("What stops ransomware from spreading across servers?", new String[]{"Network segmentation", "Opening all SMB ports", "Disabling updates"}, 0),
                new Question("How do you recover files without paying ransom?", new String[]{"Offline immutable backups", "Click email attachments", "Format boot drive"}, 0),
                new Question("Most common entry point for ransomware?", new String[]{"Phishing emails", "Monitor cables", "UPS battery"}, 0)
        }));

        list.add(new BuildingInfo("CITY HOSPITAL", "Phishing Breach", "HIGH", 220, 545, new Color(70, 240, 160), new Question[]{
                new Question("Which control stops stolen passwords from working?", new String[]{"Multi-Factor Auth (MFA)", "Shorter passwords", "Sticky notes on desk"}, 0),
                new Question("How to verify a suspicious urgent email?", new String[]{"Check sender domain & call", "Click link immediately", "Forward to everyone"}, 0),
                new Question("What protects sensitive patient records at rest?", new String[]{"Strong AES encryption", "Public file sharing", "Default passwords"}, 0)
        }));

        list.add(new BuildingInfo("TELECOM TOWER", "Man-in-the-Middle", "MEDIUM", 1060, 545, new Color(255, 100, 150), new Question[]{
                new Question("Which protocol encrypts data in transit?", new String[]{"TLS / HTTPS", "Plain HTTP", "Unencrypted FTP"}, 0),
                new Question("What verifies a server's authentic identity?", new String[]{"Digital SSL Certificates", "IP address alone", "Browser history"}, 0),
                new Question("How to secure remote admin connections?", new String[]{"Encrypted VPN + SSH", "Open Telnet", "Public Wi-Fi without VPN"}, 0)
        }));

        return list;
    }
}