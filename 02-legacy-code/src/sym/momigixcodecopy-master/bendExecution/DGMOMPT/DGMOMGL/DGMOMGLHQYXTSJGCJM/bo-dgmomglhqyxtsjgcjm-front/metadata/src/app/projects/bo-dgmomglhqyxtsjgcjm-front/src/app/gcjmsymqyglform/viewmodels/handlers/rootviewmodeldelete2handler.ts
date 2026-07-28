
import { Injectable } from '@angular/core';
import { CommandHandler, NgCommandHandler, CommandContext } from '@farris/devkit';

import { GCJMSYMQYGLFormFrmControllerService as GCJMSYMQYGLFormFrmControllerService1 } from '../../services/gcjmsymqyglform_frm_controller';
import { ListDataService as ListDataService1 } from '@farris/command-services';

@Injectable()
@NgCommandHandler({
    commandName: 'rootviewmodeldelete2'
})
export class rootviewmodeldelete2Handler extends CommandHandler {
    constructor(
        public _GCJMSYMQYGLFormFrmControllerService1: GCJMSYMQYGLFormFrmControllerService1,
        public _ListDataService1: ListDataService1
    ) {
        super();
    }

    schedule() {
        this.addTask('delete', (context: CommandContext) => {
            const args = [
                '{COMMAND~/params/id}', 
                '{COMMAND~/params/flag}'
                    ];
            return this.invoke(this._GCJMSYMQYGLFormFrmControllerService1, 'delete', args, context);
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