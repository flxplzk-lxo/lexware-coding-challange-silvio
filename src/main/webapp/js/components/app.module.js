(function () {
    // ########################## MODULE DECLARATION #####################################

    /**
     * @name "com.lexware.examples.survey"
     *
     * this is the app; The application structure is highly modularized in order to separate concerns.
     * Each module defines its own dependencies an tries to hide technological decisions. each module can be used
     * as standalone app or plugn with very less effort.
     *
     * 
     *
     * @type {angular.Module}
     */
    angular.module("com.lexware.examples.survey", [
        "com.lexware.examples.survey.authentication",
        "com.lexware.examples.survey.toolbar",
        "com.lexware.examples.survey.dashboard",
        "com.lexware.examples.survey.detail",
        "com.lexware.examples.survey.editor",
        "com.lexware.examples.survey.error",
        "com.lexware.examples.survey.routes"
    ]);
}());
