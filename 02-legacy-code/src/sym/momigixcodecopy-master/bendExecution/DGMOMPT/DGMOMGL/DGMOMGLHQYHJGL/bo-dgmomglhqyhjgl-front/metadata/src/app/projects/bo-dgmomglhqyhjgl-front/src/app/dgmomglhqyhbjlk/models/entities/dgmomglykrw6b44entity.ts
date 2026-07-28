
import { Entity, NgField, NgObject, EntityList, NgList, NgDynamic, DynamicEntity, NgEntity } from '@farris/devkit';

@NgEntity({
    originalCode: "MomMigrationTaskId",
    nodeCode: "momMigrationTaskId"
})
export class DGMOMGLYKRW6b44Entity extends Entity {

    @NgField({
        originalDataField: 'MomMigrationTaskId',
        dataField: 'momMigrationTaskId',
        primary: true,
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomMigrationTaskId.MomMigrationTaskId',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momMigrationTaskId: string;

    @NgField({
        originalDataField: 'ID',
        dataField: 'momMigrationTaskId_ID',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomMigrationTaskId.MomMigrationTaskId_ID',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momMigrationTaskId_ID: string;

    @NgField({
        originalDataField: 'MomExecutionStatus',
        dataField: 'momMigrationTaskId_MomExecutionStatus',
        originalDataFieldType: 'Enum',
        defaultValue: '',
        initValue: '0',
        path: 'MomMigrationTaskId.MomMigrationTaskId_MomExecutionStatus',
    })
    momMigrationTaskId_MomExecutionStatus: any;

    @NgField({
        originalDataField: 'MomTansferTime',
        dataField: 'momMigrationTaskId_MomTansferTime',
        originalDataFieldType: 'DateTime',
        initValue: '0001-01-01T00:00:00',
        path: 'MomMigrationTaskId.MomMigrationTaskId_MomTansferTime',
        enableTimeZone: true,
    })
    momMigrationTaskId_MomTansferTime: string;

    @NgField({
        originalDataField: 'MomTaskTime',
        dataField: 'momMigrationTaskId_MomTaskTime',
        originalDataFieldType: 'DateTime',
        initValue: '0001-01-01T00:00:00',
        path: 'MomMigrationTaskId.MomMigrationTaskId_MomTaskTime',
        enableTimeZone: true,
    })
    momMigrationTaskId_MomTaskTime: string;

    @NgField({
        originalDataField: 'MomEmployeeld',
        dataField: 'momMigrationTaskId_MomEmployeeld',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomMigrationTaskId.MomMigrationTaskId_MomEmployeeld',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momMigrationTaskId_MomEmployeeld: string;

    @NgField({
        originalDataField: 'MomGenerationMethod',
        dataField: 'momMigrationTaskId_MomGenerationMethod',
        originalDataFieldType: 'Enum',
        defaultValue: '',
        initValue: '0',
        path: 'MomMigrationTaskId.MomMigrationTaskId_MomGenerationMethod',
    })
    momMigrationTaskId_MomGenerationMethod: any;

    @NgField({
        originalDataField: 'MomTaskNumber',
        dataField: 'momMigrationTaskId_MomTaskNumber',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomMigrationTaskId.MomMigrationTaskId_MomTaskNumber',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momMigrationTaskId_MomTaskNumber: string;

    @NgField({
        originalDataField: 'MomWarehouseId',
        dataField: 'momMigrationTaskId_MomWarehouseId',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomMigrationTaskId.MomMigrationTaskId_MomWarehouseId',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momMigrationTaskId_MomWarehouseId: string;

    @NgField({
        originalDataField: 'MomBakingTime',
        dataField: 'momMigrationTaskId_MomBakingTime',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomMigrationTaskId.MomMigrationTaskId_MomBakingTime',

        validRules: [
            {
                type: 'maxLength',
                constraints: [255],
                message: '最大长度为255',
            }
        ]
    })
    momMigrationTaskId_MomBakingTime: string;

    @NgField({
        originalDataField: 'MomBakingTemperature',
        dataField: 'momMigrationTaskId_MomBakingTemperature',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomMigrationTaskId.MomMigrationTaskId_MomBakingTemperature',

        validRules: [
            {
                type: 'maxLength',
                constraints: [255],
                message: '最大长度为255',
            }
        ]
    })
    momMigrationTaskId_MomBakingTemperature: string;

    @NgField({
        originalDataField: 'MomSumBakingVolume',
        dataField: 'momMigrationTaskId_MomSumBakingVolume',
        originalDataFieldType: 'Number',
        initValue: 0,
        path: 'MomMigrationTaskId.MomMigrationTaskId_MomSumBakingVolume',
    })
    momMigrationTaskId_MomSumBakingVolume: any;

    @NgField({
        originalDataField: 'MomWaitBakingVolume',
        dataField: 'momMigrationTaskId_MomWaitBakingVolume',
        originalDataFieldType: 'Number',
        initValue: 0,
        path: 'MomMigrationTaskId.MomMigrationTaskId_MomWaitBakingVolume',
    })
    momMigrationTaskId_MomWaitBakingVolume: any;

    @NgField({
        originalDataField: 'MomBakingDetails',
        dataField: 'momMigrationTaskId_MomBakingDetails',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomMigrationTaskId.MomMigrationTaskId_MomBakingDetails',

        validRules: [
            {
                type: 'maxLength',
                constraints: [500],
                message: '最大长度为500',
            }
        ]
    })
    momMigrationTaskId_MomBakingDetails: string;

}