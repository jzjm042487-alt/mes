
import { Injectable } from '@angular/core';
import { CommandHandler, NgCommandHandler, CommandContext } from '@farris/devkit';

import { ListDataService as ListDataService1 } from '@farris/command-services';
import { GCJMHQYJDGLFrmControllerService as GCJMHQYJDGLFrmControllerService1 } from '../../services/gcjmhqyjdgl_frm_controller';

@Injectable()
@NgCommandHandler({
    commandName: 'rootviewmodeldelete1'
})
export class rootviewmodeldelete1Handler extends CommandHandler {
    constructor(
        public _ListDataService1: ListDataService1,
        public _GCJMHQYJDGLFrmControllerService1: GCJMHQYJDGLFrmControllerService1
    ) {
        super();
    }

    schedule() {
        this.addTask('delete', (context: CommandContext) => {
            const args = [
                '{COMMAND~/params/id}', 
                '{COMMAND~/params/flag}'
                    ];
            return this.invoke(this._GCJMHQYJDGLFrmControllerService1, 'delete', args, context);
        });

        this.addTask('refresh', (context: CommandContext) => {
            const args = [
                '{COMMAND~/params/loadCmdName}', 
                '{COMMAND~/params/loadCmdFrameId}'
                    ];
            return this.invoke(this._ListDataService1, 'refresh', args, context);
        });

        this.addLink('delete', 'refresh', `1==1`);
    }
}