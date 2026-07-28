
import { Injectable } from '@angular/core';
import { CommandHandler, NgCommandHandler, CommandContext } from '@farris/devkit';

import { DesignatedWeldingMaterialSubstitutionFrmControllerService as DesignatedWeldingMaterialSubstitutionFrmControllerService1 } from '../../services/designatedweldingmaterialsubstitution_frm_controller';

@Injectable()
@NgCommandHandler({
    commandName: 'rootviewmodeladdmaterial1'
})
export class Modalcontainer0985designatedweldingmaterialsubstitutionrootviewmodeladdmaterial1Handler extends CommandHandler {
    constructor(
        public _DesignatedWeldingMaterialSubstitutionFrmControllerService1: DesignatedWeldingMaterialSubstitutionFrmControllerService1
    ) {
        super();
    }

    schedule() {
        this.addTask('addmaterial', (context: CommandContext) => {
            const args = [];
            return this.invoke(this._DesignatedWeldingMaterialSubstitutionFrmControllerService1, 'addmaterial', args, context);
        });

    }
}