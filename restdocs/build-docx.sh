#!/usr/bin/env bash

asciidoctor -b html5 -d book -o - \
    -a data-uri \
    -a docinfo=shared \
    -a stylesdir=css/ \
    -a stylesheet=asciidoctor.css \
    -a linecss=true \
    -a source-highlighter=highlight.js \
	-a highlightjsdir=js/highlight \
	-a highlightjs-theme=atom-one-dark-reasonable \
	index.adoc \
	| pandoc --from html --to docx --output index.docx
