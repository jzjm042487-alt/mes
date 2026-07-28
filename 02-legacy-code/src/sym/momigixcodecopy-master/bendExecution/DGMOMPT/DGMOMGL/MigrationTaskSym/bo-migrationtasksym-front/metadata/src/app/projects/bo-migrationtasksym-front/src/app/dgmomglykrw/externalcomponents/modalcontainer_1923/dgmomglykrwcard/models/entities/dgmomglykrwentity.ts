
import { Entity, NgField, NgObject, EntityList, NgList, NgDynamic, DynamicEntity, NgEntity } from '@farris/devkit';
import { Modalcontainer1923dgmomglykrwcardDGMOMGLYKRWMXEntity } from './dgmomglykrwmxentity';
import { Modalcontainer1923dgmomglykrwcardDGMOMGLLJJCKGLCKXXEb95Entity } from './dgmomglljjckglckxxeb95entity';
import { Modalcontainer1923dgmomglykrwcardGspUserF195Entity } from './gspuserf195entity';
import { Modalcontainer1923dgmomglykrwcardAdministrativeInfo9e2cEntity } from './administrativeinfo9e2centity';
import { Modalcontainer1923dgmomglykrwcardDgYjyClassesManage11d0Entity } from './dgyjyclassesmanage11d0entity';

@NgEntity({
    originalCode: "DGMOMGLYKRW",
    nodeCode: "dgmomglykrws"
})
export class Modalcontainer1923dgmomglykrwcardDGMOMGLYKRWEntity extends Entity {

    @NgField({
        originalDataField: 'ID',
        dataField: 'id',
        primary: true,
        originalDataFieldType: 'String',
        initValue: '',
        path: 'ID',

        validRules: [
            {
                type: 'required',
                constraints: [true],
            },
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    id: string;

    @NgField({
        originalDataField: 'Version',
        dataField: 'version',
        originalDataFieldType: 'DateTime',
        initValue: '0001-01-01T00:00:00',
        path: 'Version',
        enableTimeZone: true,
    })
    version: string;

    @NgField({
        originalDataField: 'MomTaskNumber',
        dataField: 'momTaskNumber',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomTaskNumber',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momTaskNumber: string;

    @NgField({
        originalDataField: 'MomGenerationMethod',
        dataField: 'momGenerationMethod',
        originalDataFieldType: 'Enum',
        defaultValue: '',
        initValue: '0',
        path: 'MomGenerationMethod',
    })
    momGenerationMethod: any;

    @NgField({
        originalDataField: 'MomTaskTime',
        dataField: 'momTaskTime',
        originalDataFieldType: 'DateTime',
        initValue: '0001-01-01T00:00:00',
        path: 'MomTaskTime',
        enableTimeZone: true,
    })
    momTaskTime: string;

    @NgField({
        originalDataField: 'MomExecutionStatus',
        dataField: 'momExecutionStatus',
        originalDataFieldType: 'Enum',
        defaultValue: '',
        initValue: '0',
        path: 'MomExecutionStatus',
    })
    momExecutionStatus: any;

    @NgField({
        originalDataField: 'MomTansferTime',
        dataField: 'momTansferTime',
        originalDataFieldType: 'DateTime',
        initValue: '0001-01-01T00:00:00',
        path: 'MomTansferTime',
        enableTimeZone: true,
    })
    momTansferTime: string;

    @NgField({
        originalDataField: 'MomDataState',
        dataField: 'momDataState',
        originalDataFieldType: 'Boolean',
        initValue: false,
        path: 'MomDataState',
    })
    momDataState: any;

    @NgField({
        originalDataField: 'MomNote',
        dataField: 'momNote',
        originalDataFieldType: 'Text',
        initValue: '',
        path: 'MomNote',
    })
    momNote: any;

    @NgField({
        originalDataField: 'MomBakingTime',
        dataField: 'momBakingTime',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomBakingTime',

        validRules: [
            {
                type: 'maxLength',
                constraints: [255],
                message: '最大长度为255',
            }
        ]
    })
    momBakingTime: string;

    @NgField({
        originalDataField: 'MomBakingTemperature',
        dataField: 'momBakingTemperature',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomBakingTemperature',

        validRules: [
            {
                type: 'maxLength',
                constraints: [255],
                message: '最大长度为255',
            }
        ]
    })
    momBakingTemperature: string;

    @NgField({
        originalDataField: 'MomSumBakingVolume',
        dataField: 'momSumBakingVolume',
        originalDataFieldType: 'Number',
        initValue: 0,
        path: 'MomSumBakingVolume',
    })
    momSumBakingVolume: any;

    @NgField({
        originalDataField: 'MomWaitBakingVolume',
        dataField: 'momWaitBakingVolume',
        originalDataFieldType: 'Number',
        initValue: 0,
        path: 'MomWaitBakingVolume',
    })
    momWaitBakingVolume: any;

    @NgField({
        originalDataField: 'MomBakingDetails',
        dataField: 'momBakingDetails',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomBakingDetails',

        validRules: [
            {
                type: 'maxLength',
                constraints: [500],
                message: '最大长度为500',
            }
        ]
    })
    momBakingDetails: string;

    @NgList({
        dataField: 'dgmomglykrwmxs',
        originalDataField: '',
        type: Modalcontainer1923dgmomglykrwcardDGMOMGLYKRWMXEntity

    })

    dgmomglykrwmxs: EntityList<Modalcontainer1923dgmomglykrwcardDGMOMGLYKRWMXEntity>;
    @NgObject({
        dataField: 'momWarehouseId',
        originalDataField: 'MomWarehouseId',
        type: Modalcontainer1923dgmomglykrwcardDGMOMGLLJJCKGLCKXXEb95Entity
    })
    momWarehouseId: Modalcontainer1923dgmomglykrwcardDGMOMGLLJJCKGLCKXXEb95Entity;
    @NgObject({
        dataField: 'momEmployeeld',
        originalDataField: 'MomEmployeeld',
        type: Modalcontainer1923dgmomglykrwcardGspUserF195Entity
    })
    momEmployeeld: Modalcontainer1923dgmomglykrwcardGspUserF195Entity;
    @NgObject({
        dataField: 'momCreateEdit',
        originalDataField: 'MomCreateEdit',
        type: Modalcontainer1923dgmomglykrwcardAdministrativeInfo9e2cEntity
    })
    momCreateEdit: Modalcontainer1923dgmomglykrwcardAdministrativeInfo9e2cEntity;
    @NgObject({
        dataField: 'momClassesId',
        originalDataField: 'MomClassesId',
        type: Modalcontainer1923dgmomglykrwcardDgYjyClassesManage11d0Entity
    })
    momClassesId: Modalcontainer1923dgmomglykrwcardDgYjyClassesManage11d0Entity;
}