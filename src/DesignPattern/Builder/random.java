package DesignPattern.Builder;

public class random {
    private String databaseUrl;
    private String username;
    private String password;
    private int maxConnections;
    private boolean enableCache;
    private boolean isReadOnly;

    public void databaseUrl(String databaseUrl) {
        this.databaseUrl = databaseUrl;
    }

    public void username(String username) {
        this.username = username;
    }

    public void password(String password) {
        this.password = password;
    }

    public void maxConnections(int maxConnections) {
        this.maxConnections = maxConnections;
    }

    public void enableCache(boolean enableCache) {
        this.enableCache = enableCache;
    }

    public void isReadOnly(boolean readOnly) {
        isReadOnly = readOnly;

    }
}
