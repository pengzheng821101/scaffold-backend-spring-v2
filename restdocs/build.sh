#!/usr/bin/env bash

asciidoctor -b html5 -d book -o index.html \
    -a data-uri \
    -a docinfo=shared \
    -a stylesdir=css/ \
    -a stylesheet=asciidoctor.css \
    -a linecss=true \
	index.adoc
