
import { Injectable } from '@angular/core';
import { CommandHandler, NgCommandHandler, CommandContext } from '@farris/devkit';

import { MomReportingEquipmentFrmControllerService as MomReportingEquipmentFrmControllerService1 } from '../../services/momreportingequipment_frm_controller';

@Injectable()
@NgCommandHandler({
    commandName: 'toolBarItemClick'
})
export class toolBarItemClickHandler extends CommandHandler {
    constructor(
        public _MomReportingEquipmentFrmControllerService1: MomReportingEquipmentFrmControllerService1
    ) {
        super();
    }

    schedule() {
        this.addTask('toolBarItemClick', (context: CommandContext) => {
            const args = [];
            return this.invoke(this._MomReportingEquipmentFrmControllerService1, 'toolBarItemClick', args, context);
        });

    }
}