
import { Injectable } from '@angular/core';
import { CommandHandler, NgCommandHandler, CommandContext } from '@farris/devkit';

import { DesignatedWeldingMaterialSubstitutionFrmControllerService as DesignatedWeldingMaterialSubstitutionFrmControllerService1 } from '../../services/designatedweldingmaterialsubstitution_frm_controller';

@Injectable()
@NgCommandHandler({
    commandName: 'rootviewmodeladdcomponent1'
})
export class Modalcontainer0985designatedweldingmaterialsubstitutionrootviewmodeladdcomponent1Handler extends CommandHandler {
    constructor(
        public _DesignatedWeldingMaterialSubstitutionFrmControllerService1: DesignatedWeldingMaterialSubstitutionFrmControllerService1
    ) {
        super();
    }

    schedule() {
        this.addTask('addcomponent', (context: CommandContext) => {
            const args = [];
            return this.invoke(this._DesignatedWeldingMaterialSubstitutionFrmControllerService1, 'addcomponent', args, context);
        });

    }
}