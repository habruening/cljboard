(defproject cljboard "0.1-SNAPSHOT"
  :license {:name "MPL 2.0"
            :url "https://www.mozilla.org/en-US/MPL/2.0/"}
  :dependencies []
  :plugins [[org.jank-lang/lein-jank "2026.06-2"]]
  :middleware [leiningen.jank/middleware]
  :main cljboard.main
  :profiles {:base {:jank {:target-dir "target/debug"
                           :optimization-level 0}}
             :release {:jank {:target-dir "target/release"
                              :optimization-level 3}}}
  :jank {:include-dirs ["/usr/include/gtk-4.0"
                        "/usr/include/pango-1.0"
                        "/usr/include/glib-2.0"
                        "/usr/lib/x86_64-linux-gnu/glib-2.0/include"
                        "/usr/include/sysprof-6"
                        "/usr/include/harfbuzz"
                        "/usr/include/freetype2"
                        "/usr/include/libpng16"
                        "/usr/include/libmount"
                        "/usr/include/blkid"
                        "/usr/include/fribidi"
                        "/usr/include/cairo"
                        "/usr/include/pixman-1"
                        "/usr/include/gdk-pixbuf-2.0"
                        "/usr/include/x86_64-linux-gnu"
                        "/usr/include/webp"
                        "/usr/include/graphene-1.0"
                        "/usr/lib/x86_64-linux-gnu/graphene-1.0/include"]
         :linked-libraries ["gtk-4"
                        "pangocairo-1.0"
                        "pango-1.0"
                        "harfbuzz"
                        "gdk_pixbuf-2.0"
                        "cairo-gobject"
                        "cairo"
                        "vulkan"
                        "graphene-1.0"
                        "gio-2.0"
                        "gobject-2.0"
                        "glib-2.0"]
         :library-dirs ["/usr/lib/x86_64-linux-gnu"]
         })
