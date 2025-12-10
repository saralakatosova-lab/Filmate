package sk.upjs.ics;

import com.mysql.cj.jdbc.MysqlDataSource;
import org.springframework.jdbc.core.JdbcOperations;
import org.springframework.jdbc.core.JdbcTemplate;
import sk.upjs.ics.film.FilmDao;
import sk.upjs.ics.film.MySqlFilmDao;
import sk.upjs.ics.interpret.InterpretDao;
import sk.upjs.ics.interpret.MysqlInterpretDao;
import sk.upjs.ics.interpretVoFilme.InterpretVoFilmeDao;
import sk.upjs.ics.interpretVoFilme.MysqlInterpretVoFilmeDao;
import sk.upjs.ics.krajina.KrajinaDao;
import sk.upjs.ics.krajina.MysqlKrajinaDao;
import sk.upjs.ics.pouzivatel.MySqlPouzivatelDao;
import sk.upjs.ics.pouzivatel.PouzivatelDao;
import sk.upjs.ics.security.AuthDao;
import sk.upjs.ics.security.MySqlAuthDao;
import sk.upjs.ics.spravaZoznamov.MysqlSpravaZoznamov;
import sk.upjs.ics.spravaZoznamov.SpravaZoznamovDao;
import sk.upjs.ics.videnyFilm.MySqlVidenyFilm;
import sk.upjs.ics.videnyFilm.VidenyFilmDao;
import sk.upjs.ics.zaner.MysqlZanerDao;
import sk.upjs.ics.zaner.ZanerDao;
import sk.upjs.ics.zoznamFilmov.MySqlZoznamFilmovDao;
import sk.upjs.ics.zoznamFilmov.ZoznamFilmov;
import sk.upjs.ics.zoznamFilmov.ZoznamFilmovDao;

public enum Factory {
    INSTANCE;

    private volatile JdbcOperations jdbcOperations;
    private volatile FilmDao filmDao;
    private volatile PouzivatelDao pouzivatelDao;
    private volatile VidenyFilmDao videnyFilmDao;
    private volatile ZoznamFilmovDao zoznamFilmovDao;
    private volatile AuthDao authDao;
    private volatile InterpretDao interpretDao;
    private volatile InterpretVoFilmeDao interpretVoFilmeDao;
    private volatile SpravaZoznamovDao spravaZoznamovDao;
    private volatile ZanerDao zanerDao;
    private volatile KrajinaDao krajinaDao;

    private final Object lock = new Object();

    public JdbcOperations getMysqlJdbcOperations() {
        if (jdbcOperations == null) {
            synchronized (lock) {
                if (jdbcOperations == null) {
                    var dataSource = new MysqlDataSource();
                    dataSource.setUrl(System.getProperty("DB_JDBC", "jdbc:mysql://localhost:3306/filmate"));
                    dataSource.setUser(System.getProperty("DB_USER", "filmate"));
                    dataSource.setPassword(System.getProperty("DB_PASSWORD", "Filmate1."));
                    jdbcOperations = new JdbcTemplate(dataSource);
                }
            }
        }
        return jdbcOperations;
    }

    public FilmDao getFilmDao() {
        if (filmDao == null) {
            synchronized (lock) {
                if (filmDao == null) {
                    filmDao = new MySqlFilmDao(getMysqlJdbcOperations());
                }
            }
        }
        return filmDao;
    }

    public PouzivatelDao getPouzivatelDao() {
        if (pouzivatelDao == null) {
            synchronized (lock) {
                if (pouzivatelDao == null) {
                    pouzivatelDao = new MySqlPouzivatelDao(getMysqlJdbcOperations());
                }
            }
        }
        return pouzivatelDao;
    }

    public VidenyFilmDao getVidenyFilmDao() {
        if (videnyFilmDao == null) {
            synchronized (lock) {
                if (videnyFilmDao == null) {
                    videnyFilmDao = new MySqlVidenyFilm(getMysqlJdbcOperations());
                }
            }
        }
        return videnyFilmDao;
    }

    public ZoznamFilmovDao getZoznamFilmovDao() {
        if (zoznamFilmovDao == null) {
            synchronized (lock) {
                if (zoznamFilmovDao == null) {
                    zoznamFilmovDao = new MySqlZoznamFilmovDao(getMysqlJdbcOperations());
                }
            }
        }
        return zoznamFilmovDao;
    }

    public AuthDao getAuthDao() {
        if (authDao == null) {
            synchronized (lock) {
                if (authDao == null) {
                    authDao = new MySqlAuthDao(getMysqlJdbcOperations());
                }
            }
        }
        return authDao;
    }

    public InterpretDao getInterpretDao() {
        if (interpretDao == null) {
            synchronized (lock) {
                if (interpretDao == null) {
                    interpretDao = new MysqlInterpretDao(getMysqlJdbcOperations());
                }
            }
        }
        return interpretDao;
    }

    public InterpretVoFilmeDao getInterpretVoFilmeDao() {
        if (interpretVoFilmeDao == null) {
            synchronized (lock) {
                if (interpretVoFilmeDao == null) {
                    interpretVoFilmeDao = new MysqlInterpretVoFilmeDao(getMysqlJdbcOperations());
                }
            }
        }
        return interpretVoFilmeDao;
    }

    public SpravaZoznamovDao getSpravaZoznamovDao() {
        if (spravaZoznamovDao == null) {
            synchronized (lock) {
                if (spravaZoznamovDao == null) {
                    spravaZoznamovDao = new MysqlSpravaZoznamov(getMysqlJdbcOperations());
                }
            }
        }
        return spravaZoznamovDao;
    }

    public KrajinaDao getKrajinaDao() {
        if (krajinaDao == null) {
            synchronized (lock) {
                if (krajinaDao == null) {
                    krajinaDao = new MysqlKrajinaDao(getMysqlJdbcOperations());
                }
            }
        }
        return krajinaDao;
    }

    public ZanerDao getZanerDao() {
        if (zanerDao == null) {
            synchronized (lock) {
                if (zanerDao == null) {
                    zanerDao = new MysqlZanerDao(getMysqlJdbcOperations());
                }
            }
        }
        return zanerDao;
    }
}

