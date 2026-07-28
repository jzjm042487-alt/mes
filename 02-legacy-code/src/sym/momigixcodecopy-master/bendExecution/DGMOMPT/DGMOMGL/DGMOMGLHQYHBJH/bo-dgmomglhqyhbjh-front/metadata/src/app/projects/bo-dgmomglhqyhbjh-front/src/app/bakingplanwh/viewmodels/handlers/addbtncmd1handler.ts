
import { Injectable } from '@angular/core';
import { CommandHandler, NgCommandHandler, CommandContext } from '@farris/devkit';

import { BakingPlanWHFrmControllerService as BakingPlanWHFrmControllerService1 } from '../../services/bakingplanwh_frm_controller';
import { CommandService as CommandService1 } from '@farris/command-services';

@Injectable()
@NgCommandHandler({
    commandName: 'AddBtnCmd1'
})
export class AddBtnCmd1Handler extends CommandHandler {
    constructor(
        public _BakingPlanWHFrmControllerService1: BakingPlanWHFrmControllerService1,
        public _CommandService1: CommandService1
    ) {
        super();
    }

    schedule() {
        this.addTask('execute', (context: CommandContext) => {
            const args = [
                '{COMMAND~/params/execute_命令名称}', 
                '{COMMAND~/params/execute_框架id}'
                    ];
            return this.invoke(this._CommandService1, 'execute', args, context);
        });

        this.addTask('momTeamGroupMomTeamGroupMomTeamNameLookupPicking', (context: CommandContext) => {
            const args = [];
            return this.invoke(this._BakingPlanWHFrmControllerService1, 'momTeamGroupMomTeamGroupMomTeamNameLookupPicking', args, context);
        });

        this.addLink('execute', 'momTeamGroupMomTeamGroupMomTeamNameLookupPicking', `1==1`);
    }
}