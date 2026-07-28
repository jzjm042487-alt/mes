
import { Entity, NgField, NgObject, EntityList, NgList, NgDynamic, DynamicEntity, NgEntity } from '@farris/devkit';
import { DGMOMGLSYMPDMXEntity } from './dgmomglsympdmxentity';
import { DGMOMGLLJJCKGLCKXXFd34Entity } from './dgmomglljjckglckxxfd34entity';
import { DGMOMGLLJJCKGLKCMX119aEntity } from './dgmomglljjckglkcmx119aentity';
import { AdministrativeInfo0f53Entity } from './administrativeinfo0f53entity';
import { DGMOMGLLJJCKGLKQXXAf84Entity } from './dgmomglljjckglkqxxaf84entity';

@NgEntity({
    originalCode: "DGMOMGLSYMPD",
    nodeCode: "dgmomglsympds",
    allowEmpty: true
})
export class DGMOMGLSYMPDEntity extends Entity {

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
        originalDataField: 'MomTaskCode',
        dataField: 'momTaskCode',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomTaskCode',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momTaskCode: string;

    @NgField({
        originalDataField: 'MomDesignatedPeopleId',
        dataField: 'momDesignatedPeopleId',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomDesignatedPeopleId',

        validRules: [
            {
                type: 'maxLength',
                constraints: [4000],
                message: '最大长度为4000',
            }
        ]
    })
    momDesignatedPeopleId: string;

    @NgField({
        originalDataField: 'MomInventoryState',
        dataField: 'momInventoryState',
        originalDataFieldType: 'Enum',
        defaultValue: '',
        initValue: '0',
        path: 'MomInventoryState',
    })
    momInventoryState: any;

    @NgField({
        originalDataField: 'MomDataState',
        dataField: 'momDataState',
        originalDataFieldType: 'Boolean',
        initValue: false,
        path: 'MomDataState',
    })
    momDataState: any;

    @NgField({
        originalDataField: 'MomDesignatedPeopleName',
        dataField: 'momDesignatedPeopleName',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomDesignatedPeopleName',

        validRules: [
            {
                type: 'maxLength',
                constraints: [4000],
                message: '最大长度为4000',
            }
        ]
    })
    momDesignatedPeopleName: string;

    @NgField({
        originalDataField: 'MomWareProcess',
        dataField: 'momWareProcess',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomWareProcess',

        validRules: [
            {
                type: 'maxLength',
                constraints: [3000],
                message: '最大长度为3000',
            }
        ]
    })
    momWareProcess: string;

    @NgList({
        dataField: 'dgmomglsympdmxs',
        originalDataField: '',
        type: DGMOMGLSYMPDMXEntity

    })

    dgmomglsympdmxs: EntityList<DGMOMGLSYMPDMXEntity>;
    @NgObject({
        dataField: 'momWareHouseId',
        originalDataField: 'MomWareHouseId',
        type: DGMOMGLLJJCKGLCKXXFd34Entity
    })
    momWareHouseId: DGMOMGLLJJCKGLCKXXFd34Entity;
    @NgObject({
        dataField: 'momInventoryDetailsId',
        originalDataField: 'MomInventoryDetailsId',
        type: DGMOMGLLJJCKGLKCMX119aEntity
    })
    momInventoryDetailsId: DGMOMGLLJJCKGLKCMX119aEntity;
    @NgObject({
        dataField: 'momCreateEdit',
        originalDataField: 'MomCreateEdit',
        type: AdministrativeInfo0f53Entity
    })
    momCreateEdit: AdministrativeInfo0f53Entity;
    @NgObject({
        dataField: 'momReservoirArea',
        originalDataField: 'MomReservoirArea',
        type: DGMOMGLLJJCKGLKQXXAf84Entity
    })
    momReservoirArea: DGMOMGLLJJCKGLKQXXAf84Entity;
}