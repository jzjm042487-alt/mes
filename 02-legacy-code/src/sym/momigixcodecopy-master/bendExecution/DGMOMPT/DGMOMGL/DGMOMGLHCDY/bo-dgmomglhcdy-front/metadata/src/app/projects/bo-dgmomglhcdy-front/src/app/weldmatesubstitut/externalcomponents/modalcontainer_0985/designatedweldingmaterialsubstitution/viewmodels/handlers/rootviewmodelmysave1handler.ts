
import { Injectable } from '@angular/core';
import { CommandHandler, NgCommandHandler, CommandContext } from '@farris/devkit';

import { DesignatedWeldingMaterialSubstitutionFrmControllerService as DesignatedWeldingMaterialSubstitutionFrmControllerService1 } from '../../services/designatedweldingmaterialsubstitution_frm_controller';

@Injectable()
@NgCommandHandler({
    commandName: 'rootviewmodelmysave1'
})
export class Modalcontainer0985designatedweldingmaterialsubstitutionrootviewmodelmysave1Handler extends CommandHandler {
    constructor(
        public _DesignatedWeldingMaterialSubstitutionFrmControllerService1: DesignatedWeldingMaterialSubstitutionFrmControllerService1
    ) {
        super();
    }

    schedule() {
        this.addTask('mysave', (context: CommandContext) => {
            const args = [
                '{COMMAND~/params/mainid}'
                    ];
            return this.invoke(this._DesignatedWeldingMaterialSubstitutionFrmControllerService1, 'mysave', args, context);
        });

    }
}