
import { Injectable } from '@angular/core';
import { CommandHandler, NgCommandHandler, CommandContext } from '@farris/devkit';

import { LJCKWHFrmControllerService as LJCKWHFrmControllerService1 } from '../../services/ljckwh_frm_controller';

@Injectable()
@NgCommandHandler({
    commandName: 'basicformviewmodelmomProductionPlanMomProductionPlanmomJobNumberBeforeShow1'
})
export class Modalcontainer3328ljckwhbasicformviewmodelmomProductionPlanMomProductionPlanmomJobNumberBeforeShow1Handler extends CommandHandler {
    constructor(
        public _LJCKWHFrmControllerService1: LJCKWHFrmControllerService1
    ) {
        super();
    }

    schedule() {
        this.addTask('momProductionPlanMomProductionPlanmomJobNumberBeforeShow', (context: CommandContext) => {
            const args = [
                '{COMMAND~/params/momstoreidck}'
                    ];
            return this.invoke(this._LJCKWHFrmControllerService1, 'momProductionPlanMomProductionPlanmomJobNumberBeforeShow', args, context);
        });

    }
}